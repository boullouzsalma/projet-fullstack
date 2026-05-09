package com.estore.review.controller;
import com.estore.review.dto.*;
import com.estore.review.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/reviews") @RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(@Valid @RequestBody ReviewRequest request) { return reviewService.createReview(request); }
    @GetMapping("/product/{productId}") public List<ReviewResponse> getProductReviews(@PathVariable Long productId) { return reviewService.getProductReviews(productId); }
}
