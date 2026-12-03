package vn.rikkei.jobmatch.application;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ApplicationRepository extends JpaRepository<JobApplication, Long> {

    boolean existsByJobIdAndCandidateEmailIgnoreCase(Long jobId, String candidateEmail);

    List<JobApplication> findByJobIdOrderByAppliedAtAscIdAsc(Long jobId);

    List<JobApplication> findByJobIdAndStatusOrderByAppliedAtAscIdAsc(Long jobId, String status);

    @Query("select a.job.level, count(a) from JobApplication a group by a.job.level")
    List<Object[]> countApplicationsByJobLevel();
}
