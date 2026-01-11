package com.example.saffron.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // --- USER IDENTIFICATION ---
    @Column(nullable = false)
    private Long userId;

    private String userName;

    // --- PRODUCT DETAILS ---
    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Double amount;

    // --- TRANSACTIONAL METADATA ---
    private LocalDateTime orderDate;

    // This links the purchase to the external payment gateway
    private String razorpayOrderId;

    // PENDING, PAID, or FAILED
    private String paymentStatus = "PENDING";

    /** * PROVENANCE STATUS (Integer Logic)
     * 0 = HARVESTED (Kashmir)
     * 1 = LAB_TESTING (ISO 3632)
     * 2 = PACKAGED (HeyRam Vault)
     * 3 = SHIPPED (In Transit)
     */
    private Integer status = 0;

    // Constructor to automatically set the date
    public Order() {
        this.orderDate = LocalDateTime.now();
    }

    // --- GETTERS AND SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public String getRazorpayOrderId() { return razorpayOrderId; }
    public void setRazorpayOrderId(String razorpayOrderId) { this.razorpayOrderId = razorpayOrderId; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}