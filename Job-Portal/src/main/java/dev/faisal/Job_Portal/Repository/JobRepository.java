package dev.faisal.Job_Portal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import dev.faisal.Job_Portal.Model.Jobs;

public interface JobRepository extends JpaRepository<Jobs, Integer> {
}
