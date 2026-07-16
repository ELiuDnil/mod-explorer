package cn.selibert.dataProcessor.conf;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.rest5_client.Rest5ClientTransport;
import co.elastic.clients.transport.rest5_client.low_level.Rest5Client;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.apache.hc.core5.http.Header;
import org.apache.hc.core5.http.message.BasicHeader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Configuration
@RequiredArgsConstructor
public class ElasticsearchConfig {

    private final ElasticsearchProperties elasticsearchProperties;
    private final ObjectMapper objectMapper;

    @Bean(destroyMethod = "close")
    public ElasticsearchClient elasticsearchClient() {

        String auth = Base64.getEncoder().encodeToString(
                (elasticsearchProperties.getUsername() + ":" + elasticsearchProperties.getPassword()).getBytes(StandardCharsets.UTF_8)
        );

        Rest5Client client = Rest5Client.builder(
                URI.create(elasticsearchProperties.getHost())
        ).setDefaultHeaders(new Header[]{
                new BasicHeader("Authorization", "Basic " + auth)
        }).build();

        Rest5ClientTransport transport = new Rest5ClientTransport(
                client,
                new JacksonJsonpMapper(objectMapper)
        );

        return new ElasticsearchClient(transport);
    }
}
