package cn.selibert.dataProcessor.entity;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class ModDocument {

    private Long id;

    private String name;
    private String summary;
    private String description;
    private String author;

    private String searchText;

    private String category;
    private List<String> tags;
    private Boolean adultContent;

    private Long downloads;
    private Long endorsement;
    private Double popularityScore;

    private String contentHash;
    private Instant updateAt;
}
