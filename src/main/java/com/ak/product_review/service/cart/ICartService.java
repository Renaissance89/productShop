package com.ak.product_review.service.cart;



import com.ak.product_review.dto.CartDto;
import com.ak.product_review.model.Cart;
import com.ak.product_review.model.User;

import java.math.BigDecimal;

public interface ICartService {
    Cart getCart(Long id);
    void clearCart(Long id);
    BigDecimal getTotalPrice(Long id);

    Cart initializeNewCart(User user);

    Cart getCartByUserId(Long userId);

    CartDto convertToDto(Cart cart);
}
