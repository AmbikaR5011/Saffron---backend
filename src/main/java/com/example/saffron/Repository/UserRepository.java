package com.example.saffron.Repository;

import com.example.saffron.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // You can add finding by username later for login
    User findByUsername(String username);
}
