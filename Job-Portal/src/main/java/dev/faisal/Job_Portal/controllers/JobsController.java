package dev.faisal.Job_Portal.controllers;

import dev.faisal.Job_Portal.Model.Jobs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.batch.BatchProperties;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import dev.faisal.Job_Portal.Repository.JobRepository;

@Controller
@RequestMapping(path="/jobs")
public class JobsController {

    @Autowired
    private JobRepository jobRepository;


    @PostMapping(path="/jobadd")
    public @ResponseBody String addNewJob (@RequestParam String title, @RequestParam String description, @RequestParam Integer salary, @RequestParam String location,@RequestParam String postedBy) {
        Jobs newJob=new Jobs();
        newJob.setTitle(title);
        newJob.setDescription(description);
        newJob.setSalary(salary);
        newJob.setLocation(location);
        newJob.setPostedBy(postedBy);
        jobRepository.save(newJob);
        return "Saved";
    }

    @GetMapping(path="/alljobs")
    public @ResponseBody Iterable<Jobs> getAllJobs() {
        return jobRepository.findAll();
    }
}
