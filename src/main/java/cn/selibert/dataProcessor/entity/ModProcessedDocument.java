package cn.selibert.dataProcessor.entity;

import lombok.Data;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class ModProcessedDocument {

    /**
     * 基础信息
     */
    private Long modId;
    private String uid;
    private String name;
    private String author;
    private String version;
    private String summary;

    /**
     * Processor 输出
     */
    private String cleanedSummary;

    /**
     * 去 BBCode、HTML 后的正文
     */
    private String cleanedDescription;

    /**
     * 最终用于全文搜索的文本
     */
    private String searchText;

    /**
     * Processor 计算
     */
    private String contentHash;

    /**
     * 可选增强字段
     */
    private List<String> tags = new ArrayList<>();

    private List<String> dependencies = new ArrayList<>();

    private List<String> compatibility = new ArrayList<>();

    private List<String> features = new ArrayList<>();

    /**
     * 排序相关
     */
    private Double popularityScore;

    /**
     * Metadata
     */
    private String category;

    private Long downloads;

    private Long endorsements;

    private Boolean adultContent;

    private Instant createdAt;

    private Instant updatedAt;

    private List<String> getSearchableTexts() {
        return List.of(
                this.name,
                this.author,
                this.summary,
                this.cleanedDescription,
                this.category
        );
    }

    public String getSearchableText() {
        return this.getSearchableTexts()
                .stream()
                .filter(StringUtils::hasLength)
                .collect(Collectors.joining("\n"));
    }
}