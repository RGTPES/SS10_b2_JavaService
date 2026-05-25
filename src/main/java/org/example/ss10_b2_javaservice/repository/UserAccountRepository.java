package org.example.ss10_b2_javaservice.repository;

import org.example.ss10_b2_javaservice.model.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
