package com.session10_bai2.service;


import com.session10_bai2.dto.CreateAccountRequest;
import com.session10_bai2.entity.User;
import com.session10_bai2.entity.UserAccount;
import com.session10_bai2.repository.UserAccountRepository;
import com.session10_bai2.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AccountService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {
        log.info("Tao tai khoan cho userId: {} | So du: {}",
                request.getUserId(), request.getBalance());

        User user = userRepository.findById(request.getUserId())
                .orElse(null);

        if (user == null) {
            log.warn("Khong tim thay user khi tao tai khoan."
                    + " UserId: {}", request.getUserId());
            throw new RuntimeException(
                    "Khong tim thay user voi id: " + request.getUserId());
        }

        UserAccount account = new UserAccount(
                user, request.getBalance());
        UserAccount saved = userAccountRepository.save(account);

        log.info("Tao tai khoan thanh cong."
                        + " AccountId: {} | UserId: {} | So du: {}",
                saved.getId(), user.getId(), saved.getBalance());

        return saved;
    }
}
