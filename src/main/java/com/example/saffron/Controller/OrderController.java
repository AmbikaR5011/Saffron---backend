package com.example.saffron.Controller;

import com.example.saffron.Model.Order;
import com.example.saffron.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // 1. Get all orders (For AdminVault - The Global Ledger)
    @GetMapping
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // 2. Get orders for a specific user (For Patron Registry)
    @GetMapping("/user/{userId}")
    public List<Order> getUserOrders(@PathVariable Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // 3. Place a new order (From Shopping Bag)
    @PostMapping("/place")
    public Order placeOrder(@RequestBody Order order) {
        // Set default status to 0 (Harvested) if not provided
        if (order.getStatus() == null) {
            order.setStatus(0);
        }
        return orderRepository.save(order);
    }

    // 4. Update order status (For Admin control over Provenance Journey)
    // Now correctly accepts Integer to match your Order Model
    @PutMapping("/{id}/status")
    public Order updateOrderStatus(@PathVariable Long id, @RequestBody Integer newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}