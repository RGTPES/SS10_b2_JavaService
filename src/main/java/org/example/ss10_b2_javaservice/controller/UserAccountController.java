package org.example.ss10_b2_javaservice.controller;

import jakarta.validation.Valid;
import org.example.ss10_b2_javaservice.model.dto.UserAccountCreateDTO;
import org.example.ss10_b2_javaservice.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class UserAccountController {
    @Autowired
    private UserAccountService userAccountService;

    @PostMapping
    public ResponseEntity<?> createAccount(@Valid @RequestBody UserAccountCreateDTO userAccountCreateDTO) {
        return userAccountService.createAccount(userAccountCreateDTO);
    }
}
