package com.session10_bai2.dto;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateOrderRequest {

    @NotNull(message = "UserId khong duoc null")
    private Long userId;

    @NotNull(message = "Tong tien khong duoc null")
    @Positive(message = "Tong tien phai lon hon 0")
    private Double totalAmount;

    public CreateOrderRequest() {}

    public Long getUserId() { return userId; }
    public Double getTotalAmount() { return totalAmount; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setTotalAmount(Double t) { this.totalAmount = t; }
}