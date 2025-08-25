package dev.faisal.Job_Portal.Repository;

import dev.faisal.Job_Portal.Model.Applications;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface ApplicationRepository extends JpaRepository<Applications,Integer> {
    List<Applications> findByUserId(Long userId);
    List<Applications> findByJobId(Long jobId);
}
