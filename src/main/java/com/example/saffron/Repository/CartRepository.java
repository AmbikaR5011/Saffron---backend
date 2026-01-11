package com.example.saffron.Repository;

import com.example.saffron.Model.CartItem;
import com.example.saffron.DTO.CartResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {

    // FIX: Add this line to resolve the error in your Controller
    List<CartItem> findByUserId(Long userId);

    // This is the query we used for the luxury cart view
    @Query("SELECT new com.example.saffron.DTO.CartResponse(c.id, g.title, g.imageUrl, g.price, g.category) " +
            "FROM CartItem c JOIN GalleryItem g ON c.productId = g.id " +
            "WHERE c.userId = :userId")
    List<CartResponse> findCartDetailsByUserId(@Param("userId") Long userId);
}