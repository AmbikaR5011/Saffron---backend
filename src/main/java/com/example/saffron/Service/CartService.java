package com.example.saffron.Service;

import com.example.saffron.DTO.CartResponse;
import com.example.saffron.Model.CartItem; // Import your CartItem model
import com.example.saffron.Repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    public List<CartResponse> getCartDetailsByUser(Long userId) {
        return cartRepository.findCartDetailsByUserId(userId);
    }

    // FIX: Add this method to resolve the Controller error
    public int getCartCountByUserId(Long userId) {
        List<CartItem> items = cartRepository.findByUserId(userId);
        return items.stream()
                .mapToInt(item -> item.getQuantity() != null ? item.getQuantity() : 0)
                .sum();
    }

    public void removeItemFromCart(Long userId, Long itemId) {
        // Implementation for removing single item
        cartRepository.deleteById(itemId);
    }

    public void clearUserCart(Long userId) {
        // Implementation for clearing cart after checkout
        List<CartItem> items = cartRepository.findByUserId(userId);
        cartRepository.deleteAll(items);
    }
}