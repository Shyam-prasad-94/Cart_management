package com.example.cart_management.dto;

public class CartRequestDTO {

	private int customerId;
	private int productId;
	private int quantity;
	private double price;

	// Getters and Setters

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "CartRequestDTO [customerId=" + customerId + ", productId=" + productId + ", quantity=" + quantity
				+ ", price=" + price + "]";
	}

}
