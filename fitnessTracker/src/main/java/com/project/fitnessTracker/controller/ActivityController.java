package com.project.fitnessTracker.controller;

import com.project.fitnessTracker.dto.ActivityRequest;
import com.project.fitnessTracker.dto.ActivityResponse;
import com.project.fitnessTracker.model.Activity;
import com.project.fitnessTracker.service.ActivityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;
    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest activityRequest){
        return ResponseEntity.ok(activityService.trackActivity(activityRequest));

    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader(value="X-User-Id") String userId){
        return ResponseEntity.ok(activityService.getUserActivities(userId));

    }
}
