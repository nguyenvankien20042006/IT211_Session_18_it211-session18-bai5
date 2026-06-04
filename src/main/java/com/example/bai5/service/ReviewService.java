package com.example.bai5.service;

import com.example.bai5.model.dto.ReviewRequest;
import com.example.bai5.model.entity.Product;
import com.example.bai5.model.entity.Review;
import com.example.bai5.model.entity.User;
import com.example.bai5.repository.ProductRepository;
import com.example.bai5.repository.ReviewRepository;
import com.example.bai5.security.principal.UserPrincipal;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ReviewService {
    private final ProductRepository productRepository;
    private final ReviewRepository reviewRepository;

    public List<Review> viewProductReview(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        return reviewRepository.findByProduct(product);
    }

    public Review addReview(Long productId, ReviewRequest request) {
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = userPrincipal.getUser();
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
        Review review = Review.builder()
                .user(user)
                .product(product)
                .rating(request.getRating())
                .comment(request.getComment())
                .build();
        return reviewRepository.save(review);
    }
}
