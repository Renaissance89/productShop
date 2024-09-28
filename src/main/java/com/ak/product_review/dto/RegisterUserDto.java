package com.ak.product_review.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterUserDto {
    private String email;

    private String password;

    private String firstName;

    private String lastName;

//    private String fullName;

    // getters and setters here...
}