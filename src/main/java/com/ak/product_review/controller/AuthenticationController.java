package com.ak.product_review.controller;


import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.AlreadyExistsException;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateUserRequest;
import com.ak.product_review.security.jwt.JwtUtils;
import com.ak.product_review.security.user.ShopUserDetails;
import com.ak.product_review.request.LoginRequest;
import com.ak.product_review.response.ApiResponse;

import com.ak.product_review.response.JwtResponse;
import com.ak.product_review.service.AuthenticationService;
import com.ak.product_review.service.IAuthenticationService;
import com.ak.product_review.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.HttpStatus.CONFLICT;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/auth")
public class AuthenticationController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final IUserService userService;
    private final IAuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(
                            request.getEmail(), request.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateTokenForUser(authentication);
            ShopUserDetails userDetails = (ShopUserDetails) authentication.getPrincipal();
            JwtResponse jwtResponse = new JwtResponse(userDetails.getId(), jwt);
            return ResponseEntity.ok(new ApiResponse("Login Success!", jwtResponse));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse(e.getMessage(), null));
        }

    }
    @PostMapping("/signUp")
    public ResponseEntity<ApiResponse> signUp(@RequestBody CreateUserRequest request) {
        try {
            User user = authenticationService.signUp(request);
            UserDto userDto = authenticationService.convertUserToDto(user);
            return ResponseEntity.ok(new ApiResponse("signUp User Success!", userDto));
            // return ResponseEntity.status(HttpStatus.OK).build();
        } catch (AlreadyExistsException e) {
            return ResponseEntity.status(CONFLICT).body(new ApiResponse(e.getMessage(), 0));
            // return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}

//    @PostMapping("/signup")
//    public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUserDto) {
//        User registeredUser = authenticationService.signup(registerUserDto);
//
//        return ResponseEntity.ok(registeredUser);
//    }

//    @PostMapping("/login")
//    public ResponseEntity<LoginResponse> authenticate(@RequestBody LoginUserDto loginUserDto) {
//        User authenticatedUser = authenticationService.authenticate(loginUserDto);
//
//        String jwtToken = jwtService.generateToken(authenticatedUser);
//        LoginResponse loginResponse = new LoginResponse();
//        loginResponse.setToken(jwtToken);
//        loginResponse.getExpiresIn(jwtService.getExpirationTime());
////                .setToken(jwtToken)
//
////        LoginResponse loginResponse = new LoginResponse();
////        loginResponse.setToken(jwtToken);
////        loginResponse.getExpiresIn(jwtService.getExpirationTime());
//             //   .setToken(jwtToken).setExpiresIn(jwtService.getExpirationTime());
//
//        return ResponseEntity.ok(loginResponse);
//    }
//}