package cn.selibert.dataCollector.client.graphql;

import lombok.Data;

import java.util.List;

@Data
public class GraphQLResponse<T> {

    private T data;
    private List<GraphQLError> errors;

    public boolean hasErrors(){
        return errors != null && !errors.isEmpty();
    }

    @Data
    public static class GraphQLError {
        private String message;
    }
}
