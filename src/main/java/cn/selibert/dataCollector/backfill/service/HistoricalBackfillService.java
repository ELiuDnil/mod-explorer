package cn.selibert.dataCollector.backfill.service;

import cn.selibert.dataCollector.backfill.entity.BackfillState;
import cn.selibert.dataCollector.backfill.repository.BackfillStateRepository;
import cn.selibert.dataCollector.client.graphql.ModsQueryResult;
import cn.selibert.dataCollector.client.graphql.NexusGraphQLClient;
import cn.selibert.dataCollector.storage.service.RawDataStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Slf4j
@Component
@RequiredArgsConstructor
public class HistoricalBackfillService {

    private static final int PAGE_SIZE = 80;

    private final NexusGraphQLClient nexusGraphQLClient;
    private final BackfillStateRepository backfillStateRepository;
    private final RawDataStore rawDataStore;

    public void runBackfill(){
        BackfillState backfillState = backfillStateRepository.findById(1L)
                .orElseGet(this::initState);
        if ("COMPLETED".equals(backfillState.getStatus())){
            log.info("历史回填任务已完成,跳过.");
            return;
        }

        Integer currentOffset = backfillState.getCurrentOffset();
        while (true){
            ModsQueryResult.ModPage modsPage = nexusGraphQLClient.getModsPage(currentOffset, PAGE_SIZE);
            if (modsPage.getNodes().isEmpty()){
                break;
            }

            modsPage.getNodes().stream().filter(ModsQueryResult.ModDTO::isValidForIndexing).forEach(rawDataStore::save);

            currentOffset += modsPage.getNodes().size();

            backfillState.setCurrentOffset(currentOffset);
            backfillState.setTotalCount(modsPage.getTotalCount());
            backfillState.setLastUpdatedAt(Instant.now());
            backfillStateRepository.save(backfillState);

            log.info("回填进度: {}/{}", currentOffset, modsPage.getTotalCount());
        }

        backfillState.setStatus("COMPLETED");
        backfillStateRepository.save(backfillState);
        log.info("历史回填完成，共处理 {} 条数据", currentOffset);
    }

    private BackfillState initState(){
        BackfillState backfillState = new BackfillState();
        backfillState.setCurrentOffset(0);
        backfillState.setStatus("RUNNING");
        return backfillState;
    }

}
