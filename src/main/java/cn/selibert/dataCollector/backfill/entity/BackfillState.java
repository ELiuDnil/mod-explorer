package cn.selibert.dataCollector.backfill.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.Instant;

@Entity
@Table(name = "backfill_state")
@Data
public class BackfillState {

    @Id
    private Long id = 1L;

    private Integer currentOffset = 0;

    private Integer totalCount;

    private String status = "NOT_STARTED"; // NOT_STARTED / RUNNING / COMPLETED / FAILED

    private Instant lastUpdatedAt;
}
