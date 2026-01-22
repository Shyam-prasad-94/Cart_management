package com.example.cart_management.controller;

import com.example.cart_management.dto.CartRequestDTO;
import com.example.cart_management.entity.Cart;
import com.example.cart_management.service.CartService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

	private final CartService cartService;

	public CartController(CartService cartService) {
		this.cartService = cartService;
	}

	@PostMapping("/add")
	public Cart addToCart(@RequestBody CartRequestDTO dto) {
		return cartService.addToCart(dto);
	}

	@GetMapping("/{customerId}")
	public List<Cart> getCart(@PathVariable int customerId) {
		return cartService.getCartByCustomer(customerId);
	}

	@PutMapping("/update/{cartId}/{change}")
	public Cart updateQuantity(
	        @PathVariable int cartId,
	        @PathVariable int change) {
	    return cartService.updateQuantity(cartId, change);
	}

	@DeleteMapping("/remove/{cartId}")
	public void removeItem(@PathVariable int cartId) {
		cartService.removeFromCart(cartId);
	}
}
