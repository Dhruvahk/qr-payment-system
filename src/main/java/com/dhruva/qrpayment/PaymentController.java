package com.dhruva.qrpayment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.dhruva.qrpayment.LoginRequest;
import java.time.LocalDateTime;
import java.util.List;
@RestController
@CrossOrigin
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

        @PostMapping("/pay")
        public PaymentResponse pay(@RequestBody PaymentRequest request) {
            return paymentService.pay(request);

    }
    @PostMapping("/register")
    public PaymentResponse register(@RequestBody RegisterRequest request) {
        return paymentService.register(request);
    }

    @PostMapping("/login")
    public PaymentResponse login(@RequestBody LoginRequest request) {
        return paymentService.login(request);
    }
    @GetMapping("/transactions/{userId}")
    public List<Transaction> getTransactions(@PathVariable Integer userId) {
        return paymentService.getUserTransactions(userId);
    }

}
