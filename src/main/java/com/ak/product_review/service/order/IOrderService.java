package com.ak.product_review.service.order;

import com.ak.product_review.dto.OrderDto;
import com.ak.product_review.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);

    OrderDto convertToDto(Order order);
}
