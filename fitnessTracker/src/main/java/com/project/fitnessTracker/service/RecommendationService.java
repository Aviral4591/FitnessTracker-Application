package com.project.fitnessTracker.service;

import com.project.fitnessTracker.dto.RecommendationRequest;
import com.project.fitnessTracker.model.Activity;
import com.project.fitnessTracker.model.Recommendation;
import com.project.fitnessTracker.model.User;
import com.project.fitnessTracker.repository.ActivityRespository;
import com.project.fitnessTracker.repository.RecommendationRepository;
import com.project.fitnessTracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    
    private final RecommendationRepository recommendationRepository;
    private final UserRepository userRepository;
    private final ActivityRespository activityRespository;

    public Recommendation generateRecommendation(RecommendationRequest request) {
        User user=userRepository.findById(request.getUserId()).orElseThrow(()->new RuntimeException("Invalid User "+request.getUserId()));
        Activity activity=activityRespository.findById(request.getActivityId()).orElseThrow(()->new RuntimeException("Invalid Activity "+request.getActivityId()));

        Recommendation recommendation=Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvements(request.getImprovements())
                .suggestions(request.getSuggestions())
                .safety(request.getSafety())
                .build();
        return recommendationRepository.save(recommendation);
    }

    public List<Recommendation> getUserRecommendation(String userId) {

        return recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }
}
