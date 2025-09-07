package com.example.feedbackformspark.repository;

import com.example.feedbackformspark.model.Feedback2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback2, Long> {
}
