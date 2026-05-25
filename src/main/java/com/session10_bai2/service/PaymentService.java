package com.session10_bai2.service;


import com.session10_bai2.dto.PaymentRequest;
import com.session10_bai2.entity.Order;
import com.session10_bai2.entity.UserAccount;
import com.session10_bai2.repository.OrderRepository;
import com.session10_bai2.repository.UserAccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
public class PaymentService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    // @Transactional: tru tien va cap nhat don hang
    // phai nam trong 1 transaction
    // neu 1 ben loi -> rollback toan bo
    @Transactional
    public Order processPayment(PaymentRequest request) {

        log.info("Bat dau xu ly thanh toan."
                        + " OrderId: {} | UserId: {} | So tien: {}",
                request.getOrderId(),
                request.getUserId(),
                request.getAmount());

        try {
            // Gia lap loi DB khi amount = 9999
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            // Kiem tra don hang ton tai
            Order order = orderRepository
                    .findById(request.getOrderId())
                    .orElse(null);

            if (order == null) {
                log.warn("Khong tim thay don hang."
                        + " OrderId: {}", request.getOrderId());
                throw new RuntimeException(
                        "Khong tim thay don hang: "
                                + request.getOrderId());
            }

            // Kiem tra don hang da PAID chua
            if ("PAID".equals(order.getStatus())) {
                log.warn("Don hang da duoc thanh toan truoc do."
                                + " OrderId: {} | Trang thai: {}",
                        order.getId(), order.getStatus());
                throw new RuntimeException(
                        "Don hang " + request.getOrderId()
                                + " da duoc thanh toan roi.");
            }

            // Kiem tra quyen so huu don hang
            if (!order.getUser().getId()
                    .equals(request.getUserId())) {
                log.warn("User khong co quyen thanh toan don hang nay."
                                + " OrderId: {} | Owner: {} | Requester: {}",
                        order.getId(),
                        order.getUser().getId(),
                        request.getUserId());
                throw new RuntimeException(
                        "User " + request.getUserId()
                                + " khong co quyen thanh toan don hang nay.");
            }

            // Kiem tra tai khoan nguoi dung
            UserAccount account = userAccountRepository
                    .findByUserId(request.getUserId())
                    .orElse(null);

            if (account == null) {
                log.warn("Khong tim thay tai khoan thanh toan."
                        + " UserId: {}", request.getUserId());
                throw new RuntimeException(
                        "Khong tim thay tai khoan cua user: "
                                + request.getUserId());
            }

            // Kiem tra so du
            if (account.getBalance() < request.getAmount()) {
                log.warn("So du tai khoan khong du."
                                + " UserId: {} | So du: {} | Can: {}",
                        request.getUserId(),
                        account.getBalance(),
                        request.getAmount());
                throw new RuntimeException(
                        "So du tai khoan khong du."
                                + " So du: " + account.getBalance()
                                + " | Can: " + request.getAmount());
            }

            // Tru tien
            double oldBalance = account.getBalance();
            account.setBalance(oldBalance - request.getAmount());
            userAccountRepository.save(account);

            // Cap nhat trang thai don hang
            order.setStatus("PAID");
            Order saved = orderRepository.save(order);

            // Thanh cong -> INFO
            log.info("Thanh toan thanh cong."
                            + " OrderId: {} | UserId: {} | So tien: {}"
                            + " | So du truoc: {} | So du sau: {}",
                    order.getId(),
                    request.getUserId(),
                    request.getAmount(),
                    oldBalance,
                    account.getBalance());

            return saved;

        } catch (RuntimeException e) {
            // Loi ket noi DB -> ERROR voi stack trace
            if (e.getMessage() != null && (e.getMessage().contains("Dut ket noi DB") || e.getMessage().contains("Đứt kết nối DB"))) {
                log.error("Loi he thong khi xu ly thanh toan."
                                + " OrderId: {} | UserId: {} | Loi: {}",
                        request.getOrderId(),
                        request.getUserId(),
                        e.getMessage(), e);
            }
            // Nem lai de GlobalExceptionHandler xu ly
            throw e;
        }
    }
}