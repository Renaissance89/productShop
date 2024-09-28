package com.ak.product_review.service;

import com.ak.product_review.dto.ReviewDto;
import com.ak.product_review.dto.UserDto;
import com.ak.product_review.exceptions.ResourceNotFoundException;
import com.ak.product_review.model.Product;
import com.ak.product_review.model.Review;
import com.ak.product_review.model.User;
import com.ak.product_review.repository.ReviewRepository;
import com.ak.product_review.repository.UserRepository;
import com.ak.product_review.request.CreateReviewRequest;
import com.ak.product_review.request.UpdateReviewRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ReviewService implements  IReviewService{
    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final IUserService userService;
    private final  IProductService productService;
    private final ModelMapper modelMapper;

    @Override
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("review not found"));
    }



    @Override
    public Review CreateReview(Long userId,Long ProductId,CreateReviewRequest request) {
        User user = userService.getUserById(userId);
        Product product = productService.getProductById(ProductId);
        Review review1 = new Review();
        review1.setDescription(request.getDescription());
        review1.setUser(user);
        review1.setProduct(product);

        return reviewRepository.save(review1);
    }

    @Override
    public Review updateReview(UpdateReviewRequest request, Long reviewId) {
        return  reviewRepository.findById(reviewId).map(existingReview ->{
            existingReview.setDescription (request.getDescription());
            return reviewRepository.save(existingReview);
        }).orElseThrow(() -> new ResourceNotFoundException("review not found!"));
    }


    @Override
    public ReviewDto convertToReviewDto(Review review) {
        return modelMapper.map(review,ReviewDto.class);
    }

    //    @Override
//    public Review getReviewById(Long id) {
//        return reviewRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("No image found with id: " + id));
//    }
//
    @Override
    public void deleteReviewById(Long id) {
        reviewRepository.findById(id).ifPresentOrElse(reviewRepository::delete,()->{
            throw new ResourceNotFoundException("on review with id "+id);});
    }

//    @Override
//    public List<Review> getAllReviews() {
//        return reviewRepository.findAll();
//    }

//    public List<ReviewDto> getConvertedReviews(List<Review> reviews) {
//        return reviews.stream().map(this::convertToDto).toList();
//    }

//    public ReviewDto convertToDto(Review review) {
//        ReviewDto reviewDto = modelMapper.map(review,ReviewDto.class);
//        User user = reviewDto = review
//        List<UserDto> userDtos = users.stream()
//                .map(user -> modelMapper.map(user, UserDto.class))
//                .toList();
//        reviewDto.setUsers(userDtos);
////        return reviewDto;
//        return null;
//    }
//
//
//
////
//    @Override
//    public List<ReviewDto> CreateReview(Long userId, Review description) {
//        User user = userService.getUserById(userId);
//
//        List<ReviewDto> createUserReview = new ArrayList<>();
//        try{
//             Review review = new Review();
//            review.setDescription(description);
//            review.setUser(user);
//            Review savedReview = reviewRepository.save(review);
//            reviewRepository.save(savedReview);
//
//            ReviewDto reviewDto = new ReviewDto();
//            reviewDto.setId(savedReview.getId());
//            reviewDto.setDescription(savedReview.getDescription());
//            createUserReview.add(reviewDto);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        return createUserReview;
//    }

}
