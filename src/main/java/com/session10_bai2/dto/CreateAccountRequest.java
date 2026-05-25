package com.session10_bai2.dto;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateAccountRequest {

    @NotNull(message = "UserId khong duoc null")
    private Long userId;

    @NotNull(message = "So du khong duoc null")
    @Positive(message = "So du phai lon hon 0")
    private Double balance;

    public CreateAccountRequest() {}

    public Long getUserId() { return userId; }
    public Double getBalance() { return balance; }
    public void setUserId(Long userId) { this.userId = userId; }
    public void setBalance(Double balance) { this.balance = balance; }
}