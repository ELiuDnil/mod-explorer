package cn.selibert.dataProcessor.service;

import cn.selibert.dataCollector.storage.entity.RawMod;
import cn.selibert.dataCollector.storage.repository.RawModRepository;
import cn.selibert.dataProcessor.entity.BulkResult;
import cn.selibert.dataProcessor.entity.ModDocument;
import cn.selibert.dataProcessor.entity.ProcessorContext;
import cn.selibert.dataProcessor.mapper.ModDocumentMapper;
import cn.selibert.dataProcessor.processor.ModProcessor;
import cn.selibert.dataProcessor.repository.ModDocumentRepository;
import static cn.selibert.dataProcessor.repository.ModDocumentRepository.BULK_SIZE;
import com.google.common.collect.Iterables;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DataProcessorService {

    private final RawModRepository rawModRepository;
    private final ModProcessor modProcessor;
    private final ModDocumentMapper modDocumentMapper;
    private final ModDocumentRepository modDocumentRepository;

    public void save(List<RawMod> rawModList){
        List<ModDocument> modDocumentList = rawModList.stream()
                .map(ProcessorContext::new)
                .peek(modProcessor::process)
                .map(i -> modDocumentMapper.toDocument(i.getModProcessedDocument()))
                .toList();
        BulkResult result = modDocumentRepository.bulk(modDocumentList);
        rawModRepository.batchSetProcessStatus(result.getSuccessIds(), RawMod.ProcessStatus.PROCESSED);
        rawModRepository.batchSetProcessStatus(result.getFailures().stream().map(BulkResult.BulkFailure::getId).toList(), RawMod.ProcessStatus.FAILED);
    }

    @Transactional
    public void syncHistoricalData2ES(){
        long lastId = 0L;
        while (lastId != -1L){
            List<RawMod> modList = rawModRepository.findTop500Mods(lastId, RawMod.ProcessStatus.PROCESSED, BULK_SIZE);
            if (modList.isEmpty()){
                lastId = -1L;
            } else {
                lastId = Iterables.getLast(modList).getModId();
                this.save(modList);
            }
        }
    }

}
