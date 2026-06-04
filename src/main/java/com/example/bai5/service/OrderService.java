package com.example.bai5.service;

import com.example.bai5.model.entity.Order;
import com.example.bai5.model.entity.OrderItem;
import com.example.bai5.model.entity.Product;
import com.example.bai5.model.entity.User;
import com.example.bai5.repository.OrderItemRepository;
import com.example.bai5.repository.OrderRepository;
import com.example.bai5.security.principal.UserPrincipal;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public List<Order> getMyListOrders(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getListOrders() {
        return orderRepository.findAll();
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Transactional
    public Order createOrder(List<Product> products) {
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User user = (User) userPrincipal.getUser();
        Order order = new Order();

        Double total = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();
        for (Product product : products) {
            total += product.getPrice();
            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .order(order)
                    .quantity(1)
                    .priceBuy(product.getPrice())
                    .build();
            orderItems.add(orderItem);
        }

        orderItemRepository.saveAll(orderItems);
        order.setUser(user);
        order.setStatus("PENDING");
        order.setTotalMoney(total);
        return orderRepository.save(order);
    }

    public Boolean isOwnerProduct(Long productId) {
        UserPrincipal userPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Long userId = userPrincipal.getUser().getId();
        return orderRepository.isOwnerProduct(userId, productId) > 0;
    }
}
