package cn.selibert.dataCollector;

import cn.selibert.dataCollector.backfill.service.HistoricalBackfillService;
import cn.selibert.dataCollector.client.graphql.ModsQueryResult;
import cn.selibert.dataCollector.client.graphql.NexusGraphQLClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class QueryDataTest {

    @Autowired
    private NexusGraphQLClient client;

    @Test
    void justOnePageTest() {
        ModsQueryResult.ModPage modsPage = client.getModsPage(0, 20);
        for (ModsQueryResult.ModDTO modDTO : modsPage.getNodes()) {
            System.out.println(modDTO);
        }
    }

    @Autowired
    private HistoricalBackfillService historicalBackfillService;

    @Test
    void syncHistoryData() {
        historicalBackfillService.runBackfill();
    }


}