package com.session10_bai2.dto;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PaymentRequest {

    @NotNull(message = "OrderId khong duoc null")
    private Long orderId;

    @NotNull(message = "UserId khong duoc null")
    private Long userId;

    @NotNull(message = "So tien khong duoc null")
    @Positive(message = "So tien phai lon hon 0")
    private Double amount;

    public PaymentRequest() {}

    public Long getOrderId() { return orderId; }
    public Long getUserId() { return userId; }
    public Double getAmount() { return amount; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setAmount(Double amount) { this.amount = amount; }
}
