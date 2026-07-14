package cn.selibert.dataCollector.client.graphql;

import cn.selibert.dataCollector.client.conf.NexusRateLimiter;
import cn.selibert.dataCollector.client.exception.GraphQLRequestException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
@Slf4j
@RequiredArgsConstructor
public class NexusGraphQLClient {

    private final RestClient restClient;
    private final GraphQLQueryLoader loader;
    private final NexusRateLimiter rateLimiter;

    public static final String DOMAIN_NAME = "stardewvalley";

    public ModsQueryResult.ModPage getModsPage(int offset, int count) {
        return executeModsQuery(
                loader.load("mods-by-game.graphql"),
                Map.of("domain", DOMAIN_NAME, "offset", offset, "count", count)
        );
    }

    private ModsQueryResult.ModPage executeModsQuery(String query, Map<String, Object> variables) {
        rateLimiter.acquire();
        ResponseEntity<GraphQLResponse<ModsQueryResult>> response = null;
        try {
            response = restClient.post()
                    .body(new GraphQLRequest(query, variables))
                    .retrieve()
                    .onStatus(status -> status.value() == 429, ((req, resp) -> {
                        rateLimiter.onRateLimitHit();
                        throw new GraphQLRequestException("GraphQL 请求触发 429 限流");
                    }))
                    .toEntity(new ParameterizedTypeReference<>() {
                    });
        } catch (GraphQLRequestException e) {
            throw e;
        }

        GraphQLResponse<ModsQueryResult> responseBody = response.getBody();
        if (responseBody == null) {
            throw new GraphQLRequestException("response body is null.");
        }

        if (responseBody.hasErrors()) {
            String errorMessage = responseBody.getErrors()
                    .stream()
                    .map(GraphQLResponse.GraphQLError::getMessage)
                    .reduce((a, b) -> a + ";" + b)
                    .orElse("未知的 GraphGL 异常!");

            if (errorMessage.toLowerCase().contains("rate limit")
                    || errorMessage.toLowerCase().contains("too many requests")) {
                rateLimiter.onRateLimitHit();
            }

            log.warn("GraphGL 查询报错: {}", errorMessage);
            throw new GraphQLRequestException(errorMessage);
        }

        if (responseBody.getData() == null || responseBody.getData().getMods() == null){
            throw new GraphQLRequestException("GraphQL 返回数据结构异常，data.mods 为空");
        }

        rateLimiter.onSuccess();
        return responseBody.getData().getMods();
    }
}
