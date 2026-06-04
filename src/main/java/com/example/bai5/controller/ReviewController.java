package com.example.bai5.controller;

import com.example.bai5.model.dto.ReviewRequest;
import com.example.bai5.model.dto.response.ApiDataResponse;
import com.example.bai5.model.entity.Review;
import com.example.bai5.service.ReviewService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@AllArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("/products/{id}/reviews")
    @PreAuthorize("hasRole('USER') or @orderService.isOwnerProduct(#id)")
    public ResponseEntity<ApiDataResponse<Review>> addReview(@PathVariable Long id, @RequestBody ReviewRequest reviewRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create review successfully",
                reviewService.addReview(id, reviewRequest),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @GetMapping("/products/{id}/reviews")
    public ResponseEntity<ApiDataResponse<List<Review>>> getReviewsByProductId(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list review successfully",
                reviewService.viewProductReview(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
