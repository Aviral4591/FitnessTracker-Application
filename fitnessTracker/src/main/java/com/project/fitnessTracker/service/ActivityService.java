package com.project.fitnessTracker.service;

import com.project.fitnessTracker.dto.ActivityRequest;
import com.project.fitnessTracker.dto.ActivityResponse;
import com.project.fitnessTracker.model.Activity;
import com.project.fitnessTracker.model.User;
import com.project.fitnessTracker.repository.ActivityRespository;
import com.project.fitnessTracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRespository activityRespository;
    private final UserRepository  userRepository;

    public ActivityResponse trackActivity(ActivityRequest request) {
        User user=userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("Invalid User "+request.getUserId()));
        Activity activity= Activity.builder()
                .user(user)
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();
        return mapToResponse(activityRespository.save(activity));
    }

    private ActivityResponse mapToResponse(Activity activity) {

        ActivityResponse activityResponse=new ActivityResponse();
        activityResponse.setId(activity.getId());
        activityResponse.setUserId(activity.getUser().getId());
        activityResponse.setType(activity.getType());
        activityResponse.setAdditionalMetrics(activity.getAdditionalMetrics());
        activityResponse.setDuration(activity.getDuration());
        activityResponse.setCaloriesBurned(activity.getCaloriesBurned());
        activityResponse.setStartTime(activity.getStartTime());
        activityResponse.setCreatedAt(activity.getCreatedAt());
        activityResponse.setUpdatedAt(activity.getUpdatedAt());
        return activityResponse;
    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activityList=activityRespository.findByUserId(userId);

        return activityList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }
}
