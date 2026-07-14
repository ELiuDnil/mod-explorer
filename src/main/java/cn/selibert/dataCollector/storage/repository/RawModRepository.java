package cn.selibert.dataCollector.storage.repository;

import cn.selibert.dataCollector.storage.entity.RawMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RawModRepository extends JpaRepository<RawMod, Long> {
}
