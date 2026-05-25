package org.example.ss10_b2_javaservice.service;

import lombok.extern.slf4j.Slf4j;
import org.example.ss10_b2_javaservice.model.dto.PaymentRequestDTO;
import org.example.ss10_b2_javaservice.model.entity.Order;
import org.example.ss10_b2_javaservice.model.entity.User;
import org.example.ss10_b2_javaservice.model.entity.UserAccount;
import org.example.ss10_b2_javaservice.repository.OrderRepository;
import org.example.ss10_b2_javaservice.repository.UserAccountRepository;
import org.example.ss10_b2_javaservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

@Service
@Slf4j
public class PaymentService {
    private static final String PAID_STATUS = "PAID";

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    @Transactional
    public ResponseEntity<?> pay(PaymentRequestDTO paymentRequestDTO) {
        log.info("Yeu cau thanh toan order {} boi user {} voi so tien {}",
                paymentRequestDTO.getOrderId(), paymentRequestDTO.getUserId(), paymentRequestDTO.getAmount());
        try {
            if (Double.compare(paymentRequestDTO.getAmount(), 9999.0) == 0) {
                throw new RuntimeException("\u0110\u1ee9t k\u1ebft n\u1ed1i DB");
            }

            User user = userRepository.findById(paymentRequestDTO.getUserId()).orElse(null);
            if (user == null) {
                log.warn("Thanh toan that bai: khong tim thay nguoi dung {}", paymentRequestDTO.getUserId());
                return new ResponseEntity<>("Khong tim thay nguoi dung", HttpStatus.NOT_FOUND);
            }

            Order order = orderRepository.findById(paymentRequestDTO.getOrderId()).orElse(null);
            if (order == null) {
                log.warn("Thanh toan that bai: khong tim thay don hang {}", paymentRequestDTO.getOrderId());
                return new ResponseEntity<>("Khong tim thay don hang", HttpStatus.NOT_FOUND);
            }

            if (!order.getUser().getId().equals(user.getId())) {
                log.warn("Thanh toan that bai: user {} khong so huu order {}", user.getId(), order.getId());
                return new ResponseEntity<>("Nguoi dung khong so huu don hang nay", HttpStatus.FORBIDDEN);
            }

            if (PAID_STATUS.equalsIgnoreCase(order.getStatus())) {
                log.warn("Thanh toan that bai: order {} da duoc thanh toan", order.getId());
                return new ResponseEntity<>("Don hang da duoc thanh toan", HttpStatus.CONFLICT);
            }

            if (Double.compare(paymentRequestDTO.getAmount(), order.getTotalAmount()) != 0) {
                log.warn("Thanh toan that bai: so tien {} khong khop tong tien order {}",
                        paymentRequestDTO.getAmount(), order.getTotalAmount());
                return new ResponseEntity<>("So tien thanh toan khong khop tong tien don hang", HttpStatus.BAD_REQUEST);
            }

            UserAccount userAccount = userAccountRepository.findByUserId(user.getId()).orElse(null);
            if (userAccount == null) {
                log.warn("Thanh toan that bai: user {} chua co tai khoan thanh toan", user.getId());
                return new ResponseEntity<>("Nguoi dung chua co tai khoan thanh toan", HttpStatus.NOT_FOUND);
            }

            if (userAccount.getBalance() < paymentRequestDTO.getAmount()) {
                log.warn("Thanh toan that bai: tai khoan user {} khong du tien. So du {}, can {}",
                        user.getId(), userAccount.getBalance(), paymentRequestDTO.getAmount());
                return new ResponseEntity<>("Tai khoan khong du tien", HttpStatus.BAD_REQUEST);
            }

            userAccount.setBalance(userAccount.getBalance() - paymentRequestDTO.getAmount());
            order.setStatus(PAID_STATUS);

            userAccountRepository.save(userAccount);
            Order paidOrder = orderRepository.save(order);

            log.info("Thanh toan thanh cong order {} cho user {}. So du con lai {}",
                    paidOrder.getId(), user.getId(), userAccount.getBalance());
            return new ResponseEntity<>(paidOrder, HttpStatus.OK);
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            log.error("Loi he thong trong qua trinh thanh toan order {} boi user {}",
                    paymentRequestDTO.getOrderId(), paymentRequestDTO.getUserId(), e);
            return new ResponseEntity<>("Loi he thong: " + e.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
        }
    }
}
