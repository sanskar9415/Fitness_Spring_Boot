package com.project.fitness.service;

import org.springframework.stereotype.Service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    private ActivityResponse mapToResponse(Activity activity) {
       ActivityResponse response = new ActivityResponse();
       response.setId(activity.getId());
       response.setUserId(activity.getUser().getId());
       response.setType(activity.getType());
       response.setDuration(activity.getDuration());
       response.setCaloriesBurned(activity.getCaloriesBurned());
       response.setAdditionalMetrics(activity.getAdditionalMetrics());
       response.setStartTime(activity.getStartTime());
       response.setCreatedAt(activity.getCreatedAt());
       response.setUpdatedAt(activity.getUpdatedAt());
       return response;
    }
    

    public ActivityResponse trackActivity(ActivityRequest request){

        User user  = userRepository.findById(request.getUserId()).orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        Activity activity = Activity.builder()
                .user(user)
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .additionalMetrics(request.getAdditionalMetrics())
                .startTime(request.getStartTime())
                .build();

        Activity savedActivity = activityRepository.save(activity);
        return mapToResponse(savedActivity);
    }

}
