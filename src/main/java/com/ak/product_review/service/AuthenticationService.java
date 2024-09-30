package com.ak.product_review.service;

import com.ak.product_review.dto.LoginUserDto;
import com.ak.product_review.dto.RegisterUserDto;
import com.ak.product_review.exceptions.AlreadyExistsException;
import com.ak.product_review.model.User;
import com.ak.product_review.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {
    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    public AuthenticationService(
            UserRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder
    ) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User signup(RegisterUserDto input) {

        return  Optional.of(input)
                .filter(user1 -> !userRepository.existsByEmail(input.getEmail()))
                .map(req -> {
                    User user = new User();
                    user.setFirstName(input.getFirstName());
                    user.setLastName(input.getLastName());
                    user.setEmail(input.getEmail());
                    user.setPassword(passwordEncoder.encode(input.getPassword()));
                    return  userRepository.save(user);
                }) .orElseThrow(() -> new AlreadyExistsException("Oops!" +input.getEmail() +" already exists!"));

    }

    public User authenticate(LoginUserDto input) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );



        return userRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }
}
