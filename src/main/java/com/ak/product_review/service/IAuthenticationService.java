package com.ak.product_review.service;

import com.ak.product_review.dto.UserDto;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateUserRequest;

public interface IAuthenticationService {
    User signUp(CreateUserRequest request);
    UserDto convertUserToDto(User user);
}
