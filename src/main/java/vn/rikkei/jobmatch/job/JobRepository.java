package vn.rikkei.jobmatch.job;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JobRepository extends JpaRepository<Job, Long> {

    /** Chỉ tìm tin OPEN; level, skill null nghĩa là không lọc. */
    @Query("select j from Job j where j.status = 'OPEN' "
            + "and (:level is null or j.level = :level) "
            + "and (:skill is null or lower(j.skills) like concat('%', :skill, '%'))")
    Page<Job> search(@Param("level") String level, @Param("skill") String skill, Pageable pageable);

    List<Job> findByStatusOrderByIdAsc(String status);

    @Query("select j.level, count(j) from Job j where j.status = 'OPEN' group by j.level")
    List<Object[]> countOpenJobsByLevel();
}
