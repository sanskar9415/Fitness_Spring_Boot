package com.project.fitness.dto;
import java.time.LocalDateTime;
import java.util.Map;

import com.project.fitness.model.ActivityType;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ActivityRequest {
    
    private ActivityType type;
    private Map<String, Object> additionalMetrics;
    private String duration;
    private Integer caloriesBurned;
    private Integer userId;
    private LocalDateTime startTime;

}
