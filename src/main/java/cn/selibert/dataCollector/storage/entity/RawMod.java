package cn.selibert.dataCollector.storage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;

@Data
@Entity
@Table(name = "raw_mods")
public class RawMod {

    @Id
    private Long modId;

    private String uid;
    private String name;
    private String summary;

    @Column(columnDefinition = "LONGTEXT")
    private String description;

    private String version;
    private String author;
    private Long downloads;
    private Long endorsements;
    private String status;
    private Boolean adultContent;
    private Instant nexusCreatedAt;
    private Instant nexusUpdatedAt;
    private String pictureUrl;
    private String category;

    private String contentHash;

    @Column(columnDefinition = "JSON")
    private String rawJson;

    private Instant fetchedAt;
    private Instant processedAt;

    @Enumerated(EnumType.STRING)
    private ProcessStatus processStatus = ProcessStatus.PENDING;

    public enum ProcessStatus {
        PENDING,
        PROCESSED,
        FAILED
    }
}
