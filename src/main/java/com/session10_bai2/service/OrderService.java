package com.session10_bai2.service;

import com.session10_bai2.entity.Order;
import com.session10_bai2.dto.CreateOrderRequest;
import com.session10_bai2.entity.User;
import com.session10_bai2.repository.OrderRepository;
import com.session10_bai2.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {
        log.info("Tao don hang moi. UserId: {} | Tong tien: {}",
                request.getUserId(), request.getTotalAmount());

        User user = userRepository.findById(request.getUserId())
                .orElse(null);

        if (user == null) {
            log.warn("Khong tim thay user khi tao don hang."
                    + " UserId: {}", request.getUserId());
            throw new RuntimeException(
                    "Khong tim thay user voi id: " + request.getUserId());
        }

        Order order = new Order(user, request.getTotalAmount());
        Order saved = orderRepository.save(order);

        log.info("Tao don hang thanh cong."
                        + " OrderId: {} | UserId: {} | Tong tien: {} | Trang thai: {}",
                saved.getId(),
                user.getId(),
                saved.getTotalAmount(),
                saved.getStatus());

        return saved;
    }
}
