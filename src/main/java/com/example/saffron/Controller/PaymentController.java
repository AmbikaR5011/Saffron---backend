package com.example.saffron.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    // You will need the Razorpay SDK dependency in pom.xml
    @PostMapping("/create-order")
    public String createOrder(@RequestBody Double amount) {
        // Logic to communicate with Razorpay API and return an Order ID
        // For now, we will return a mock ID to test your frontend logic
        return "order_mock_" + System.currentTimeMillis();
    }
}
