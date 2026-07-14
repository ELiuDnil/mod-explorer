package cn.selibert.dataCollector.backfill.repository;

import cn.selibert.dataCollector.backfill.entity.BackfillState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BackfillStateRepository extends JpaRepository<BackfillState, Long> {
}
