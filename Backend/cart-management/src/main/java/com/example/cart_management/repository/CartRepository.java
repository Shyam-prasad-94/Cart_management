package com.example.cart_management.repository;


import com.example.cart_management.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Integer> {

    List<Cart> findByCustomerId(int customerId);
}

