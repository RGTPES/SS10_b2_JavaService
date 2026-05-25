package org.example.ss10_b2_javaservice.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b2_javaservice.model.dto.UserCreateDTO;
import org.example.ss10_b2_javaservice.model.entity.User;
import org.example.ss10_b2_javaservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<?> createUser(UserCreateDTO userCreateDTO) {
        log.info("Yeu cau tao nguoi dung moi voi username {} va email {}", userCreateDTO.getUsername(), userCreateDTO.getEmail());
        try {
            User user = new User();
            user.setUserName(userCreateDTO.getUsername());
            user.setEmail(userCreateDTO.getEmail());

            User savedUser = userRepository.save(user);
            log.info("Tao nguoi dung thanh cong voi id {}", savedUser.getId());
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Loi he thong khi tao nguoi dung", e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
