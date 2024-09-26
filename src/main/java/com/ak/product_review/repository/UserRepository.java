package com.ak.product_review.repository;

import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface UserRepository  extends JpaRepository<User,Long> {
    boolean existsByEmail(String email);


}
