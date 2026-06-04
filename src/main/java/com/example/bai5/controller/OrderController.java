package com.example.bai5.controller;

import com.example.bai5.model.dto.response.ApiDataResponse;
import com.example.bai5.model.entity.Order;
import com.example.bai5.model.entity.Product;
import com.example.bai5.security.principal.UserPrincipal;
import com.example.bai5.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;

    // Xem lịch sử đơn hàng của người dùng
    @GetMapping("/me")
    @Secured({"ROLE_USER"})
    public ResponseEntity<ApiDataResponse<List<Order>>> getMyListOrders() {
        // Lấy người dùng đăng nhập
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                orderService.getMyListOrders(userPrincipal.getUser().getId()),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // Xem toàn bộ đơn hàng của ADMIN và STAFF
    @GetMapping
    @Secured({"ROLE_ADMIN", "ROLE_STAFF"})
    public ResponseEntity<ApiDataResponse<List<Order>>> getListOrders() {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                orderService.getListOrders(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // Cập nhật trang thái đơn hàng (STAFF)
    @PatchMapping("/{id}/status")
    @Secured({"ROLE_STAFF"})
    public ResponseEntity<ApiDataResponse<Order>> updateOrderStatus(
            @PathVariable Long id,
            @RequestBody String status
    ) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                orderService.updateOrderStatus(id, status),
                HttpStatus.OK
        ), HttpStatus.OK);
    }

    // Đặt hàng (CUSTOMER)
    @PostMapping
    @Secured({"ROLE_USER"})
    public ResponseEntity<ApiDataResponse<Order>> createOrder(@RequestBody List<Product> products) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "success",
                orderService.createOrder(products),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }

}
