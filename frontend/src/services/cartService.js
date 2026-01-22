import axios from "axios";

const BASE_URL = "http://localhost:8080/api/cart";

export const getCart = (customerId) =>
  axios.get(`${BASE_URL}/${customerId}`);

export const removeFromCart = (cartId) =>
  axios.delete(`${BASE_URL}/remove/${cartId}`);

export const updateQuantity = (cartId, change) =>
  axios.put(`http://localhost:8080/api/cart/update/${cartId}/${change}`);
