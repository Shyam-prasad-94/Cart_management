import React, { useEffect, useState } from "react";
import { getCart, removeFromCart, updateQuantity } from "../services/cartService";
import "./Cart.css";

function Cart() {
  const [cart, setCart] = useState([]);
  const customerId = 1;

  const loadCart = () => {
    getCart(customerId).then(res => setCart(res.data));
  };

  useEffect(() => {
    loadCart();
  }, []);

  const handleQty = (id, change) => {
    updateQuantity(id, change).then(loadCart);
  };

  const subtotal = cart.reduce((s, i) => s + i.totalPrice, 0);
  const tax = subtotal * 0.05;
  const grandTotal = subtotal + tax;

  return (
    <div className="cart-page">
      <h2>Shopping Cart</h2>

      <div className="cart-layout">
        {/* LEFT SIDE */}
        <div className="cart-left">
          {cart.map(item => (
            <div className="cart-row" key={item.cartId}>
              <img src={item.product.imageUrl} alt="" />

              <div className="cart-info">
                <h4>{item.product.productName}</h4>
                <p>₹{item.product.price}</p>

                <div className="qty-box">
                  <button onClick={() => handleQty(item.cartId, -1)}>-</button>
                  <span>{item.quantity}</span>
                  <button onClick={() => handleQty(item.cartId, 1)}>+</button>
                </div>

                <button
                  className="link-btn"
                  onClick={() => removeFromCart(item.cartId).then(loadCart)}
                >
                  Remove
                </button>
              </div>

              <div className="item-total">
                ₹{item.totalPrice}
              </div>
            </div>
          ))}
        </div>

        {/* RIGHT SIDE */}
        <div className="cart-summary">
          <h3>Order Summary</h3>
          <div className="summary-row">
            <span>Subtotal</span>
            <span>₹{subtotal}</span>
          </div>
          <div className="summary-row">
            <span>Tax (5%)</span>
            <span>₹{tax.toFixed(2)}</span>
          </div>
          <hr />
          <div className="summary-row total">
            <span>Total</span>
            <span>₹{grandTotal.toFixed(2)}</span>
          </div>

          <button className="checkout-btn">Proceed to Checkout</button>
        </div>
      </div>
    </div>
  );
}

export default Cart;
