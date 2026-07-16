package cn.selibert.dataProcessor;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.InfoResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.util.Map;

@SpringBootTest
public class ESTest {

    @Autowired
    private ElasticsearchClient client;

    @Test
    void testConnection() throws IOException {
        InfoResponse response = client.info();
        Map<String, String> info = Map.of(
                "clusterName", response.clusterName(),
                "clusterUuid", response.clusterUuid(),
                "version", response.version().number(),
                "tagline", response.tagline()
        );
        System.out.println(info);
    }

}
