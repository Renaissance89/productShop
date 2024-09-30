package com.ak.product_review.controller;

import com.ak.product_review.dto.ProductDto;
import com.ak.product_review.dto.ReviewDto;
import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.ResourceNotFoundException;
import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import com.ak.product_review.request.CreateReviewRequest;
import com.ak.product_review.request.UpdateReviewRequest;
import com.ak.product_review.request.UserUpdateRequest;
import com.ak.product_review.response.ApiResponse;
import com.ak.product_review.service.IReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/reviews")
public class ReviewController {
    private final IReviewService reviewService;


    @GetMapping("/review/{reviewId}")
    public ResponseEntity<ApiResponse> getReviewById(@PathVariable Long reviewId) {
        try {
            Review review = reviewService.getReviewById(reviewId);
            ReviewDto reviewDto = reviewService.convertToReviewDto(review);
            return ResponseEntity.ok(new ApiResponse("Get review Success!", reviewDto));

        } catch (ResourceNotFoundException e) {
            return ResponseEntity.ok(new ApiResponse("review not found",null));
        }
    }
    @PostMapping("/create/{userId}/{productId}")
    public ResponseEntity<ApiResponse> createReview(@PathVariable Long userId,@PathVariable Long productId, @RequestBody CreateReviewRequest request){
//        try{
            Review theReview = reviewService.CreateReview(userId,productId,request);
            ReviewDto reviewDto = reviewService.convertToReviewDto(theReview);
        return ResponseEntity.ok(new ApiResponse("create review Success!", reviewDto));
//        }catch ()

    }

    @PutMapping("/{reviewId}/update")
    public ResponseEntity<ApiResponse> updateUser(@RequestBody UpdateReviewRequest request, @PathVariable Long reviewId) {
        try {
            Review review = reviewService.updateReview(request, reviewId);
            ReviewDto reviewDto = reviewService.convertToReviewDto(review);
            return ResponseEntity.ok(new ApiResponse("Update Review Success!", reviewDto));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @DeleteMapping("/review/{reviewId}/delete")
    public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long reviewId) {
        try {
            reviewService.deleteReviewById(reviewId);
            return ResponseEntity.ok(new ApiResponse("Delete review success!", reviewId));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(), null));
        }
    }
//    @GetMapping("/all")
//    public ResponseEntity<ApiResponse> getAllReviews() {
//        List<Review> reviews = reviewService.getAllReviews();
//        List<ReviewDto> convertedProducts = reviewService.getConvertedReviews(reviews);
//        return  ResponseEntity.ok(new ApiResponse("success", convertedProducts));
//    }

//    @PostMapping("/create")
//    public ResponseEntity<ApiResponse> CreateReview(@RequestBody description @RequestParam Long userId)
}
