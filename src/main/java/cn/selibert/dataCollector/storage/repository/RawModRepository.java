package cn.selibert.dataCollector.storage.repository;

import cn.selibert.dataCollector.storage.entity.RawMod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RawModRepository extends JpaRepository<RawMod, Long> {

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = """
            update RawMod m
            set m.processStatus = :status
            where m.modId in :idList
            """)
    void batchSetProcessStatus(@Param("idList") List<String> idList, @Param("status")RawMod.ProcessStatus status);
}
