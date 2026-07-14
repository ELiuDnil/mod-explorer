package cn.selibert.dataCollector.client.conf;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private final NexusApiProperties properties;
    private static final String GRAPHQL_ENDPOINT = "https://api-router.nexusmods.com/graphql";

    @Bean
    public RestClient restClient(){
        return RestClient.builder()
                .baseUrl(GRAPHQL_ENDPOINT)
                .defaultHeader("apikey",  properties.getApiKey())
                .build();
    }

}
