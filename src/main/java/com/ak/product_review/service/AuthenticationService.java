package com.ak.product_review.service;

import com.ak.product_review.data.RoleRepository;
import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.AlreadyExistsException;
import com.ak.product_review.model.Role;
import com.ak.product_review.model.User;
import com.ak.product_review.repository.ReviewRepository;
import com.ak.product_review.repository.UserRepository;
import com.ak.product_review.request.CreateUserRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
public class AuthenticationService implements IAuthenticationService {
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;
    private final ModelMapper modelMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public  User signUp(CreateUserRequest request) {
        Role userRole = roleRepository.findByName("ROLE_USER").get();
        Role adminRole = roleRepository.findByName("ROLE_ADMIN").get();
        return  Optional.of(request)
                .filter(user -> !userRepository.existsByEmail(request.getEmail()))
                .map(req -> {
                    User user = new User();
                    user.setEmail(request.getEmail());
                    user.setPassword(passwordEncoder.encode(request.getPassword()));
                    user.setFirstName(request.getFirstName());
                    user.setLastName(request.getLastName());
                    if(request.getRole().equals("user") ) {
                        user.setRoles(Set.of(userRole));
                    }else{
                        user.setRoles(Set.of(adminRole));
                    }
                    return  userRepository.save(user);
                }) .orElseThrow(() -> new AlreadyExistsException("Oops!" +request.getEmail() +" already exists!"));
    }

    @Override
    public UserDto convertUserToDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }
}
