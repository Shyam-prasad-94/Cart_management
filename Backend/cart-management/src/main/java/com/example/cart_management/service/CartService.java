package com.example.cart_management.service;

import com.example.cart_management.dto.CartRequestDTO;
import com.example.cart_management.entity.Cart;
import java.util.List;

public interface CartService {

    Cart addToCart(CartRequestDTO dto);

    List<Cart> getCartByCustomer(int customerId);

    Cart updateQuantity(int cartId, int change);

    void removeFromCart(int cartId);
}

