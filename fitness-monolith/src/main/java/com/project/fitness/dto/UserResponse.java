package com.project.fitness.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserResponse {

    private Integer id;
    private String email;
    private String firstName;
    private String lastName;

}
