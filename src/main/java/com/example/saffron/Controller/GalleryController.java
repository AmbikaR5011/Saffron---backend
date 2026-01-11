package com.example.saffron.Controller;

import com.example.saffron.Model.GalleryItem;
import com.example.saffron.Repository.GalleryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
public class GalleryController {

    @Autowired
    private GalleryRepository galleryRepository;

    // 1. Get all items - Supports the Boutique and Admin views
    @GetMapping
    public List<GalleryItem> getAllItems() {
        return galleryRepository.findAll();
    }

    // 2. Add a new item - Directly supports the AdminVault Registry
    @PostMapping
    public GalleryItem addItem(@RequestBody GalleryItem item) {
        // Business Logic: If no category is assigned, default to our luxury standard
        if (item.getCategory() == null || item.getCategory().isEmpty()) {
            item.setCategory("PRIVATE RESERVE");
        }
        return galleryRepository.save(item);
    }

    // 3. Delete an item - Standardized to match the React 'handleDelete' call
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        return galleryRepository.findById(id)
                .map(product -> {
                    galleryRepository.delete(product);
                    return ResponseEntity.ok().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}