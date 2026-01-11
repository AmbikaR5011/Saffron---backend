package com.example.saffron.Controller;

import com.example.saffron.DTO.CartResponse;
import com.example.saffron.Model.CartItem;
import com.example.saffron.Repository.CartRepository;
import com.example.saffron.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:5173")
public class CartController {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartService cartService;

    // 1. Get all items in the cart for a specific user
    @GetMapping("/{userId}")
    public List<CartResponse> getCart(@PathVariable Long userId) {
        return cartService.getCartDetailsByUser(userId);
    }

    @GetMapping("/count/{userId}")
    public ResponseEntity<Integer> getCartCount(@PathVariable Long userId) {
        int count = cartService.getCartCountByUserId(userId);
        return ResponseEntity.ok(count);
    }

    // 2. Add to Cart with Dynamic User Support
    @PostMapping("/add")
    public CartItem addToCart(@RequestBody CartItem newItem) {
        Long currentUserId = newItem.getUserId();
        List<CartItem> userCart = cartRepository.findByUserId(currentUserId);

        Optional<CartItem> existingItem = userCart.stream()
                .filter(item -> item.getProductId().equals(newItem.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem itemToUpdate = existingItem.get();
            int additionalQuantity = (newItem.getQuantity() != null) ? newItem.getQuantity() : 1;
            itemToUpdate.setQuantity(itemToUpdate.getQuantity() + additionalQuantity);
            return cartRepository.save(itemToUpdate);
        } else {
            // ERROR WAS HERE: You must handle the case where the item is new
            if (newItem.getQuantity() == null) newItem.setQuantity(1);
            return cartRepository.save(newItem);
        }
    }

    // 3. THE ACQUISITION FINALIZE (Checkout)
    // This clears the cart after a successful purchase
    @PostMapping("/checkout/{userId}")
    public ResponseEntity<String> checkout(@PathVariable Long userId) {
        List<CartItem> userItems = cartRepository.findByUserId(userId);
        if (!userItems.isEmpty()) {
            cartRepository.deleteAll(userItems);
            return ResponseEntity.ok("Acquisition Finalized and Cart Secured.");
        }
        return ResponseEntity.badRequest().body("Vault is already empty.");
    }

    // 4. Remove an item from the cart
    @DeleteMapping("/{id}")
    public void removeFromCart(@PathVariable Long id) {
        cartRepository.deleteById(id);
    }

    // Remove single item
    @DeleteMapping("/{userId}/{itemId}")
    public void removeItem(@PathVariable Long userId, @PathVariable Long itemId) {
        cartService.removeItemFromCart(userId, itemId);
    }

    // Clear entire cart after purchase
    @DeleteMapping("/clear/{userId}")
    public void clearCart(@PathVariable Long userId) {
        cartService.clearUserCart(userId);
    }
}