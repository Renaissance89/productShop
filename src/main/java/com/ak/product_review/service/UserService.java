package com.ak.product_review.service;

import com.ak.product_review.dto.ReviewDto;
import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.AlreadyExistsException;
import com.ak.product_review.exceptions.ResourceNotFoundException;
import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import com.ak.product_review.repository.UserRepository;
import com.ak.product_review.repository.ReviewRepository;
import com.ak.product_review.request.CreateUserRequest;
import com.ak.product_review.request.UserUpdateRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UserService implements IUserService {
    private final  UserRepository userRepository;
    private final ReviewRepository reviewRepository;
    private final ModelMapper modelMapper;



    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(()->new ResourceNotFoundException("user not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User createUser(CreateUserRequest request) {
        return  Optional.of(request)
                .filter(user -> !userRepository.existsByEmail(request.getEmail()))
                .map(req -> {
                    User user = new User();
                    user.setEmail(request.getEmail());
                    user.setPassword(request.getPassword());
                    user.setFirstName(request.getFirstName());
                    user.setLastName(request.getLastName());
                    return  userRepository.save(user);
                }) .orElseThrow(() -> new AlreadyExistsException("Oops!" +request.getEmail() +" already exists!"));
    }


    @Override
    public User updateUser(UserUpdateRequest request, Long userId) {
        return  userRepository.findById(userId).map(existingUser ->{
            existingUser.setFirstName(request.getFirstName());
            existingUser.setLastName(request.getLastName());
            return userRepository.save(existingUser);
        }).orElseThrow(() -> new ResourceNotFoundException("User not found!"));

    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.findById(userId).ifPresentOrElse(userRepository :: delete, () ->{
            throw new ResourceNotFoundException("User not found!");
        });
    }


    @Override
    public UserDto convertUserToDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public List<UserDto> getConvertedUsers(List<User> users) {
        return users.stream().map(this::convertToDto).toList();
    }



    @Override
    public UserDto convertToDto(User user) {
        // TODO Auto-generated method stub
        UserDto userDto = modelMapper.map(user,UserDto.class);
        List<Review> reviews = reviewRepository.findByUserId(user.getId());
        List<ReviewDto> reviewDtos = reviews.stream()
                .map(review -> modelMapper.map(review,ReviewDto.class))
                .toList();
        userDto.setReviews(reviewDtos);

        return userDto;
    }



}
