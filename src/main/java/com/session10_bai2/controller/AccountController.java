package com.session10_bai2.controller;


import com.session10_bai2.dto.CreateAccountRequest;
import com.session10_bai2.entity.UserAccount;
import com.session10_bai2.service.AccountService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<UserAccount> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {

        log.info("Nhan request tao tai khoan. UserId: {}",
                request.getUserId());

        UserAccount account = accountService.createAccount(request);
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }
}