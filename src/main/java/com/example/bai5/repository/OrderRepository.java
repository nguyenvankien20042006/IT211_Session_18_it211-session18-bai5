package com.example.bai5.repository;

import com.example.bai5.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);

    @Query("""
            select count(o) from Order o
            join OrderItem oi on o.id = oi.order.id
            join Product p on oi.product.id = p.id
            where o.user.id = :userId and p.id = :productId
            """)
    Long isOwnerProduct(Long userId, Long productId);
}
