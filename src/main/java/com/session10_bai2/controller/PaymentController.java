package com.session10_bai2.controller;

import com.session10_bai2.dto.PaymentRequest;
import com.session10_bai2.entity.Order;
import com.session10_bai2.service.PaymentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public ResponseEntity<Order> processPayment(
            @Valid @RequestBody PaymentRequest request) {

        log.info("Nhan request thanh toan."
                        + " OrderId: {} | UserId: {} | So tien: {}",
                request.getOrderId(),
                request.getUserId(),
                request.getAmount());

        Order order = paymentService.processPayment(request);
        return ResponseEntity.ok(order);
    }
}