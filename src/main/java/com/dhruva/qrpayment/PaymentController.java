package com.dhruva.qrpayment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;


@RestController
@CrossOrigin
public class PaymentController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @PostMapping("/pay")
    public String pay(@RequestBody PaymentRequest request) {

        User user = userRepository.findById(request.getUserId()).orElse(null);
        if (user == null) {
            return "User Not Found";
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return "Wrong Password";
        }

        if (user.getBalance() < request.getAmount()) {
            return "Insufficient Balance";
        }

        user.setBalance(user.getBalance() - request.getAmount());
        userRepository.save(user);

        Transaction txn = new Transaction();
        txn.setUserId(user.getId());
        txn.setAmount(request.getAmount());
        txn.setStatus("SUCCESS");
        txn.setTimestamp(LocalDateTime.now());

        transactionRepository.save(txn);

        return "SUCCESS";
    }
}
