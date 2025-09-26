package com.petfamily.services;

import com.petfamily.DTO.Item;
import com.petfamily.models.Order;
import com.petfamily.models.OrderDetail;
import com.petfamily.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    public Order saveOrder(List<Item> cartItems, Integer userId, String receiveName, String receiveAddress, String receivePhone, String note) {
        Order order = new Order();
        order.setOrderId(generateOrderId());
        order.setOrderDate(LocalDateTime.now());
        order.setUserId(userId);
        order.setReceiveName(receiveName);
        order.setReceiveAddress(receiveAddress);
        order.setReceivePhone(receivePhone);
        order.setStatus(0);
        order.setNote(note);

        List<OrderDetail> details = new ArrayList<>();
        for (Item item : cartItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setPetId(item.getId());
            detail.setPrice(item.getPrice());
            detail.setQuantity(item.getQuantity());
            details.add(detail);
        }
        order.setOrderDetails(details);

        return orderRepository.save(order);
    }

    private String generateOrderId() {
        return "DH" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
    }
}
