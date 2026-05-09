package com.estore.review.service;
import com.estore.catalog.repository.ProductRepository;
import com.estore.customer.repository.UserRepository;
import com.estore.review.dto.*;
import com.estore.review.entity.Review;
import com.estore.review.repository.ReviewRepository;
import com.estore.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
@Service @RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    public ReviewResponse createReview(ReviewRequest request) {
        if (!productRepository.existsById(request.getProductId())) throw new ResourceNotFoundException("Product not found");
        if (!userRepository.existsById(request.getUserId())) throw new ResourceNotFoundException("User not found");
        Review review = Review.builder().productId(request.getProductId()).userId(request.getUserId()).authorName(request.getAuthorName()).rating(request.getRating()).comment(request.getComment()).createdAt(LocalDateTime.now()).build();
        return toResponse(reviewRepository.save(review));
    }
    public List<ReviewResponse> getProductReviews(Long productId) {
        return reviewRepository.findByProductIdOrderByCreatedAtDesc(productId).stream().map(this::toResponse).toList();
    }
    private ReviewResponse toResponse(Review r) {
        return ReviewResponse.builder().id(r.getId()).productId(r.getProductId()).userId(r.getUserId()).authorName(r.getAuthorName()).rating(r.getRating()).comment(r.getComment()).createdAt(r.getCreatedAt()).build();
    }
}
