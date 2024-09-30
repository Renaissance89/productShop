package com.ak.product_review.service;

import com.ak.product_review.dto.UserDto;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateUserRequest;
import com.ak.product_review.request.UserUpdateRequest;

import java.util.List;

public interface IUserService {
    User getUserById(Long userId);
    List<User>getAllUsers();
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);
    UserDto convertUserToDto(User user);
   List<UserDto> getConvertedUsers(List<User> users);
    UserDto convertToDto(User user);


}
