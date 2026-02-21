package com.jobportal.service;

import com.jobportal.model.User;
import com.jobportal.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public void sendOTP(User user) {
        // Generate a 6-digit OTP
        Random rand = new Random();
        String otp = String.format("%06d", rand.nextInt(1000000));
        user.setOtp(otp);
        userRepository.save(user);
        
        // SIMULATION: In real life, send SMS/Email here
        System.out.println("-------------------------------------------------");
        System.out.println("SIMULATING SMS: Your OTP for JobPortal is: " + otp);
        System.out.println("-------------------------------------------------");
    }

    public boolean verifyOTP(String email, String enteredOtp) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null && user.getOtp().equals(enteredOtp)) {
            user.setVerified(true);
            user.setOtp(null); // Clear OTP after use
            userRepository.save(user);
            return true;
        }
        return false;
    }
}