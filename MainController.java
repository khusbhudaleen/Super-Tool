package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.model.User;
import com.jobportal.repo.JobRepository;
import com.jobportal.repo.UserRepository;
import com.jobportal.service.AuthService;
import com.jobportal.service.ResumeParserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Controller
public class MainController {

    @Autowired private UserRepository userRepo;
    @Autowired private JobRepository jobRepo;
    @Autowired private AuthService authService;
    @Autowired private ResumeParserService resumeService;

    // 1. Home Page (Job List)
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("jobs", jobRepo.findAll());
        return "index";
    }

    // 2. Registration Page
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        user.setVerified(false);
        authService.sendOTP(user); // Sends OTP to console
        return "redirect:/verify-otp?email=" + user.getEmail();
    }

    // 3. OTP Verification Page
    @GetMapping("/verify-otp")
    public String showVerifyPage(@RequestParam String email, Model model) {
        model.addAttribute("email", email);
        return "verify-otp";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String email, @RequestParam String otp) {
        if (authService.verifyOTP(email, otp)) {
            return "redirect:/dashboard";
        }
        return "redirect:/verify-otp?error=true&email=" + email;
    }

    // 4. Dashboard (Upload Resume & See Recommendations)
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // For demo, get the first logged in user
        User user = userRepo.findAll().stream().filter(u -> u.isVerified()).findFirst().orElse(null);
        
        if(user != null && user.getExtractedSkills() != null && !user.getExtractedSkills().isEmpty()) {
            // Logic: Find jobs where required skills match user skills
            List<Job> allJobs = jobRepo.findAll();
            List<Job> recommendedJobs = allJobs.stream().filter(job -> {
                String jobSkills = job.getRequiredSkills().toLowerCase();
                String userSkills = user.getExtractedSkills().toLowerCase();
                return jobSkills.contains(userSkills) || userSkills.contains(jobSkills);
            }).toList();
            
            model.addAttribute("user", user);
            model.addAttribute("recommendedJobs", recommendedJobs);
        } else {
            model.addAttribute("user", user);
            model.addAttribute("recommendedJobs", jobRepo.findAll());
        }
        
        return "dashboard";
    }

    // 5. Upload Resume
    @PostMapping("/upload-resume")
    public String uploadResume(@RequestParam("file") MultipartFile file) {
        // Get logged in user (Simulated)
        User user = userRepo.findAll().stream().filter(u -> u.isVerified()).findFirst().orElse(null);
        
        if (user != null && !file.isEmpty()) {
            String skills = resumeService.extractSkillsFromPDF(file);
            user.setExtractedSkills(skills);
            userRepo.save(user);
        }
        return "redirect:/dashboard";
    }
}