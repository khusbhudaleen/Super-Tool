package com.jobportal;

import com.jobportal.model.Job;
import com.jobportal.repo.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(JobRepository repo) {
        return args -> {
            repo.save(new Job(null, "Junior Java Dev", "TechCorp", "Needs to know Java and Spring", "Remote", 50000.0, "java,spring"));
            repo.save(new Job(null, "Senior Python Dev", "DataSystems", "Data analysis and Python", "New York", 90000.0, "python,data analysis"));
            repo.save(new Job(null, "Web Designer", "CreativeAgency", "HTML/CSS and JS", "London", 45000.0, "html,css,javascript"));
            repo.save(new Job(null, "Project Manager", "BuildIt", "Manage teams and communication", "Chicago", 80000.0, "communication,leadership"));
        };
    }
}