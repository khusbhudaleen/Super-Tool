package com.jobportal.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class ResumeParserService {

    // A dummy database of skills to look for
    private static final Set<String> KNOWN_SKILLS = new HashSet<>(Arrays.asList(
        "java", "python", "sql", "javascript", "html", "css", "spring", 
        "hibernate", "react", "angular", "nodejs", "c++", "communication", 
        "leadership", "manager", "excel", "data analysis"
    ));

    public String extractSkillsFromPDF(MultipartFile file) {
        try {
            PDDocument document = PDDocument.load(file.getBytes());
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            document.close();
            
            return analyzeText(text);
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    private String analyzeText(String text) {
        String lowerText = text.toLowerCase();
        Set<String> foundSkills = new HashSet<>();
        
        for (String skill : KNOWN_SKILLS) {
            if (lowerText.contains(skill)) {
                foundSkills.add(skill);
            }
        }
        return String.join(", ", foundSkills);
    }
}