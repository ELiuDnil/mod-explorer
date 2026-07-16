package cn.selibert.dataProcessor.repository;

import cn.selibert.dataProcessor.entity.BulkResult;
import cn.selibert.dataProcessor.entity.ModDocument;
import cn.selibert.dataProcessor.exception.ElasticsearchException;
import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.BulkRequest;
import co.elastic.clients.elasticsearch.core.BulkResponse;
import co.elastic.clients.elasticsearch.core.GetResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ModDocumentRepository {

    public static final String INDEX_NAME = "mods";
    public static final Integer BULK_SIZE = 500;

    private final ElasticsearchClient client;

    public void save(ModDocument document) {
        try {
            client.index(i -> i
                    .index(INDEX_NAME)
                    .id(document.getId().toString())
                    .document(document));
        } catch (IOException e) {
            throw new ElasticsearchException("插入 document 异常!");
        }
    }

    public BulkResult bulk(List<ModDocument> documentList) {

        BulkRequest.Builder request = new BulkRequest.Builder();
        for (ModDocument document : documentList) {
            request.operations(op -> op
                    .index(i -> i
                            .index(INDEX_NAME)
                            .id(document.getId().toString())
                            .document(document)));
        }
        try {
            return BulkResult.from(client.bulk(request.build()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public GetResponse<ModDocument> getById(String id){
        try {
            return client.get(g -> g
                    .index(INDEX_NAME)
                    .id(id), ModDocument.class);
        } catch (IOException e) {
            throw new ElasticsearchException(String.format("查询 document 异常! ID: %s", id));
        }
    }

}
