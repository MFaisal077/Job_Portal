package dev.faisal.Job_Portal.Repository;
import dev.faisal.Job_Portal.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<Users, Integer> {
}
