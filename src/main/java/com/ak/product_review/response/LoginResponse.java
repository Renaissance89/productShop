package com.ak.product_review.response;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class LoginResponse {
    private String token;

    private long expiresIn;

    public void getExpiresIn(long expirationTime) {
        this. expiresIn=expirationTime;
    }

//    public String getToken() {
//        return token;
//    }

    // Getters and setters...
}
