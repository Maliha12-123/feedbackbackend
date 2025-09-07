package com.example.feedbackformspark.controller;

import com.example.feedbackformspark.model.Feedback2;
import com.example.feedbackformspark.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "*") // allow frontend access from any domain
public class FeedbackController {

    @Autowired
    private FeedbackRepository feedbackRepository;

    // ✅ Save feedback
    @PostMapping
    public Feedback2 saveFeedback(@RequestBody Feedback2 feedback) {
        return feedbackRepository.save(feedback);
    }

    // ✅ Get all feedback
    @GetMapping
    public List<Feedback2> getAllFeedback() {
        return feedbackRepository.findAll();
    }
}
