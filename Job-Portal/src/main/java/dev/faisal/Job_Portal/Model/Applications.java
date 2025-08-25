package dev.faisal.Job_Portal.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Applications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many applications belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    // Many applications belong to one job
    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Jobs job;

    private LocalDateTime applicationDate;

    private String status; // e.g. "APPLIED", "REVIEWED", "ACCEPTED", "REJECTED"

    public Applications() {
        this.applicationDate = LocalDateTime.now();
        this.status = "APPLIED";
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Users getUser() { return user; }
    public void setUser(Users user) { this.user = user; }

    public Jobs getJob() { return job; }
    public void setJob(Jobs job) { this.job = job; }

    public LocalDateTime getApplicationDate() { return applicationDate; }
    public void setApplicationDate(LocalDateTime applicationDate) { this.applicationDate = applicationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
