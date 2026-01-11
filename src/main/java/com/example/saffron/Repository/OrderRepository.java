package com.example.saffron.Repository;

import com.example.saffron.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    // This allows the Controller to filter orders by the User ID
    List<Order> findByUserId(Long userId);
}