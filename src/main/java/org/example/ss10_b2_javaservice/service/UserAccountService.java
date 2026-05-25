package org.example.ss10_b2_javaservice.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b2_javaservice.model.dto.UserAccountCreateDTO;
import org.example.ss10_b2_javaservice.model.entity.User;
import org.example.ss10_b2_javaservice.model.entity.UserAccount;
import org.example.ss10_b2_javaservice.repository.UserAccountRepository;
import org.example.ss10_b2_javaservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserAccountService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    public ResponseEntity<?> createAccount(UserAccountCreateDTO userAccountCreateDTO) {
        log.info("Yeu cau tao tai khoan thanh toan cho user {} voi so du {}", userAccountCreateDTO.getUserId(), userAccountCreateDTO.getBalance());
        try {
            User user = userRepository.findById(userAccountCreateDTO.getUserId()).orElse(null);
            if (user == null) {
                log.warn("Khong tim thay nguoi dung {} khi tao tai khoan thanh toan", userAccountCreateDTO.getUserId());
                return new ResponseEntity<>("Khong tim thay nguoi dung", HttpStatus.NOT_FOUND);
            }

            if (userAccountRepository.existsByUserId(user.getId())) {
                log.warn("Nguoi dung {} da co tai khoan thanh toan", user.getId());
                return new ResponseEntity<>("Nguoi dung da co tai khoan thanh toan", HttpStatus.CONFLICT);
            }

            UserAccount userAccount = new UserAccount();
            userAccount.setUser(user);
            userAccount.setBalance(userAccountCreateDTO.getBalance());

            UserAccount savedAccount = userAccountRepository.save(userAccount);
            log.info("Tao tai khoan thanh toan thanh cong cho user {}", user.getId());
            return new ResponseEntity<>(savedAccount, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Loi he thong khi tao tai khoan thanh toan cho user {}", userAccountCreateDTO.getUserId(), e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
