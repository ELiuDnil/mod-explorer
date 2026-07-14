package cn.selibert.dataCollector.client.graphql;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class GraphQLQueryLoader {

    private final Map<String, String> cache = new ConcurrentHashMap<>();

    public String load(String fileName){
        return cache.computeIfAbsent(fileName, this::readFile);
    }

    private String readFile(String fileName){
        try {
            ClassPathResource resource = new ClassPathResource("graphql/" + fileName);
            return Files.readString(resource.getFile().toPath());
        } catch (IOException e) {
            throw new IllegalStateException("无法加载 GraphQL 查询文件: " + fileName, e);
        }
    }

}
