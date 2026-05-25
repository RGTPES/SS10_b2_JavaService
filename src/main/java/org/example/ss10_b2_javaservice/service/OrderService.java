package org.example.ss10_b2_javaservice.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b2_javaservice.model.dto.OrderCreateDTO;
import org.example.ss10_b2_javaservice.model.entity.Order;
import org.example.ss10_b2_javaservice.model.entity.User;
import org.example.ss10_b2_javaservice.repository.OrderRepository;
import org.example.ss10_b2_javaservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
    private static final String PENDING_STATUS = "PENDING";

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    public ResponseEntity<?> createOrder(OrderCreateDTO orderCreateDTO) {
        log.info("Yeu cau tao don hang cho user {} voi tong tien {}", orderCreateDTO.getUserId(), orderCreateDTO.getTotalAmount());
        try {
            User user = userRepository.findById(orderCreateDTO.getUserId()).orElse(null);
            if (user == null) {
                log.warn("Khong tim thay nguoi dung {} khi tao don hang", orderCreateDTO.getUserId());
                return new ResponseEntity<>("Khong tim thay nguoi dung", HttpStatus.NOT_FOUND);
            }

            Order order = new Order();
            order.setUser(user);
            order.setTotalAmount(orderCreateDTO.getTotalAmount());
            order.setStatus(PENDING_STATUS);

            Order savedOrder = orderRepository.save(order);
            log.info("Tao don hang {} thanh cong cho user {} voi trang thai {}", savedOrder.getId(), user.getId(), savedOrder.getStatus());
            return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
        } catch (Exception e) {
            log.error("Loi he thong khi tao don hang cho user {}", orderCreateDTO.getUserId(), e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
