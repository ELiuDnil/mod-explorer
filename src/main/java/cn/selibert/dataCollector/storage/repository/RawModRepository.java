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
            where m.uid in :idList
            """)
    void batchSetProcessStatus(@Param("idList") List<String> idList, @Param("status") RawMod.ProcessStatus status);

    @Query(value = """
            select m
            from RawMod m
            where m.processStatus != :excludeStatus
            and m.modId > :lastId
            order by m.modId
            limit :bulkSize
            """)
    List<RawMod> findTop500Mods(@Param("lastId") Long lastId, @Param("excludeStatus")RawMod.ProcessStatus excludeStatus, @Param("bulkSize") int bulkSize);
}
