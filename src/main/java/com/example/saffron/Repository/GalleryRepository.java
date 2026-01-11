package com.example.saffron.Repository;

import com.example.saffron.Model.GalleryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GalleryRepository extends JpaRepository<GalleryItem, Long> {
    // Basic database methods like findAll() and save() are built-in!
}
