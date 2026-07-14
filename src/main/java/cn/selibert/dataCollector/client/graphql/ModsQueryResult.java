package cn.selibert.dataCollector.client.graphql;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ModsQueryResult {

    private ModPage mods;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ModPage {
        private Integer totalCount;
        private List<ModDTO> nodes;
    }

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ModDTO {
        private Long modId;
        private String uid;
        private String name;
        private String summary;
        private String description;
        private String version;
        private String author;
        private Long downloads;
        private Long endorsements;
        private String status;
        private Boolean adultContent;
        private Instant createdAt;
        private Instant updatedAt;
        private String pictureUrl;
        private String category;

        public boolean isValidForIndexing() {
            return "published".equals(status)
                    && name != null
                    && description != null;
        }
    }

}
