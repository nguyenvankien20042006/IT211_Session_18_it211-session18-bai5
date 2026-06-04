package com.example.bai5.controller;

import com.example.bai5.model.dto.request.ProductRequest;
import com.example.bai5.model.dto.response.ApiDataResponse;
import com.example.bai5.model.entity.Product;
import com.example.bai5.model.entity.Review;
import com.example.bai5.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Product>>> getProducts() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Get list product successfully",
                productService.findAll(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PostMapping
    @Secured({"ROLE_ADMIN", "ROLE_STAFF"})
    public ResponseEntity<ApiDataResponse<Product>> createProduct(@RequestBody ProductRequest productRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create product successfully",
                productService.createProduct(productRequest),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Secured({"ROLE_ADMIN", "ROLE_STAFF"})
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(@PathVariable Long id, @RequestBody ProductRequest productRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create product successfully",
                productService.updateProduct(id, productRequest),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    @Secured({"ROLE_ADMIN", "ROLE_STAFF"})
    public ResponseEntity<ApiDataResponse<Product>> deleteProduct(@PathVariable Long id) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Create product successfully",
                productService.deleteProduct(id),
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
