package com.ak.product_review.repository;

import com.ak.product_review.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {
   List<Review> findByUserId(Long Id);
   List<Review> findByProductId(Long Id);
}
