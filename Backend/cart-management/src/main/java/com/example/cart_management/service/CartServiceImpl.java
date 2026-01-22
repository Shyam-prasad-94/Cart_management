package com.example.cart_management.service;

import com.example.cart_management.dto.CartRequestDTO;
import com.example.cart_management.entity.Cart;
import com.example.cart_management.entity.Product;
import com.example.cart_management.repository.CartRepository;
import com.example.cart_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartServiceImpl(CartRepository cartRepository,
                           ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @Override
    public Cart addToCart(CartRequestDTO dto) {

        Product product = productRepository
                .findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = new Cart();
        cart.setCustomerId(dto.getCustomerId());
        cart.setProduct(product);
        cart.setQuantity(dto.getQuantity());
        cart.setTotalPrice(product.getPrice() * dto.getQuantity());

        return cartRepository.save(cart);
    }

    @Override
    public List<Cart> getCartByCustomer(int customerId) {
        return cartRepository.findByCustomerId(customerId);
    }

    @Override
    public Cart updateQuantity(int cartId, int change) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        int newQty = cart.getQuantity() + change;

        if (newQty <= 0) {
            cartRepository.delete(cart);
            return cart; // ✅ NEVER return null
        }

        double unitPrice = cart.getProduct().getPrice();
        cart.setQuantity(newQty);
        cart.setTotalPrice(unitPrice * newQty);

        return cartRepository.save(cart);
    }

    @Override
    public void removeFromCart(int cartId) {
        cartRepository.deleteById(cartId);
    }
}
