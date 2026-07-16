package cn.selibert.dataProcessor.entity;

import co.elastic.clients.elasticsearch.core.BulkResponse;
import co.elastic.clients.elasticsearch.core.bulk.BulkResponseItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class BulkResult {

    private List<String> successIds = new ArrayList<>();

    private List<BulkFailure> failures = new ArrayList<>();

    public boolean hasFailure() {
        return !failures.isEmpty();
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BulkFailure {

        private String id;

        private int status;

        private String reason;
    }

    public static BulkResult from(BulkResponse response) {
        BulkResult bulkResult = new BulkResult();

        for (BulkResponseItem item : response.items()) {
            if (item.error() == null){
                bulkResult.getSuccessIds().add(item.id());
            } else {
                bulkResult.getFailures().add(
                        new BulkFailure(
                                item.id(),
                                item.status(),
                                item.error().reason()
                        )
                );
            }
        }

        return bulkResult;
    }
}
