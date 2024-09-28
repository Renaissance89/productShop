package com.ak.product_review.service;

import com.ak.product_review.dto.ImageDto;
import com.ak.product_review.dto.ReviewDto;
import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateReviewRequest;
import com.ak.product_review.request.CreateUserRequest;
import com.ak.product_review.request.UpdateReviewRequest;
import com.ak.product_review.request.UserUpdateRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IReviewService {
    Review getReviewById(Long id);
    void deleteReviewById(Long id);
//    List<Review> getAllReviews();
    Review CreateReview(Long userId,Long productId, CreateReviewRequest request);
    Review updateReview(UpdateReviewRequest request, Long reviewId);

//    Review CreateReview(Long userId, Review review);

    //List<ReviewDto> getConvertedReviews(List<Review> reviews);
//
    ReviewDto convertToReviewDto(Review review);

}
