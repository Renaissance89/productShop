package com.ak.product_review.controller;

import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.AlreadyExistsException;
import com.ak.product_review.exceptions.ResourceNotFoundException;
import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateUserRequest;
import com.ak.product_review.request.UserUpdateRequest;
import com.ak.product_review.response.ApiResponse;
import com.ak.product_review.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;
//import static org.springframework.http.HttpStatus.NOT_FOUND;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/users")
public class UserController {
    private final IUserService userService;

    @GetMapping("/{userId}/user")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Long userId) {
        try {
            User user = userService.getUserById(userId);
            UserDto userDto = userService.convertUserToDto(user);
            System.out.println(userDto);

            return ResponseEntity.ok(new ApiResponse("Get User Success!", userDto));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body( new ApiResponse(e.getMessage(),0));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse>  getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserDto> convertedUsers= userService.getConvertedUsers(users);
       return ResponseEntity.ok(new ApiResponse("success",convertedUsers));
    }

//    @PostMapping("/add")
//    public ResponseEntity<ApiResponse> createUser(@RequestBody CreateUserRequest request) {
//        try {
//            User user = userService.createUser(request);
//            UserDto userDto = userService.convertUserToDto(user);
//            return ResponseEntity.ok(new ApiResponse("Create User Success!", userDto));
//           // return ResponseEntity.status(HttpStatus.OK).build();
//        } catch (AlreadyExistsException e) {
//            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), 0));
//           // return ResponseEntity.status(HttpStatus.CONFLICT).build();
//        }
//    }

    @PutMapping("/{userId}/update")
    public ResponseEntity<ApiResponse> updateUser(@RequestBody UserUpdateRequest request, @PathVariable Long userId) {
        try {
            User user = userService.updateUser(request, userId);
            UserDto userDto = userService.convertUserToDto(user);
            return ResponseEntity.ok(new ApiResponse("Update User Success!", userDto));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }
    @DeleteMapping("/{userId}/delete")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId) {
        try {
            userService.deleteUser(userId);
            return ResponseEntity.ok(new ApiResponse("Delete User Success!", null));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }


}
