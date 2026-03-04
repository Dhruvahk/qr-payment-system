package com.dhruva.qrpayment;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Transactional
    public PaymentResponse pay(PaymentRequest request) {
        {

            User user = userRepository.findById(request.getUserId()).orElse(null);

            if (user == null) {
                PaymentResponse response = new PaymentResponse();
                response.setStatus("FAILED");
                response.setMessage("User Not Found");
                return response;
            }

            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                PaymentResponse response = new PaymentResponse();
                response.setStatus("FAILED");
                response.setMessage("Wrong Password");
                return response;
            }

            if (user.getBalance() < request.getAmount()) {
                PaymentResponse response = new PaymentResponse();
                response.setStatus("FAILED");
                response.setMessage("Insufficient Balance");
                response.setRemainingBalance(user.getBalance());
                return response;
            }

            user.setBalance(user.getBalance() - request.getAmount());
            userRepository.save(user);

            Transaction txn = new Transaction();
            txn.setUserId(user.getId());
            txn.setAmount(request.getAmount());
            txn.setStatus("SUCCESS");
            txn.setTimestamp(LocalDateTime.now());
            transactionRepository.save(txn);

            PaymentResponse response = new PaymentResponse();
            response.setStatus("SUCCESS");
            response.setMessage("Payment completed successfully");
            response.setRemainingBalance(user.getBalance());
            response.setTransactionId(txn.getId());

            return response;
        }
    }
    @Transactional
    public PaymentResponse register(RegisterRequest request) {

        PaymentResponse response = new PaymentResponse();

        User user = new User();
        user.setName(request.getName());

        // 🔐 Hash password automatically
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        user.setPassword(encodedPassword);

        user.setBalance(request.getInitialBalance());

        userRepository.save(user);

        response.setStatus("SUCCESS");
        response.setMessage("User registered successfully");
        response.setRemainingBalance(user.getBalance());

        return response;
    }
    @Transactional
    public PaymentResponse login(LoginRequest request) {

        PaymentResponse response = new PaymentResponse();

        User user = userRepository.findByName(request.getName());
        System.out.println("LOGIN METHOD CALLED");
        System.out.println("User fetched: " + user);

        System.out.println("Encoder object: " + passwordEncoder);
        if (user == null) {
            response.setStatus("FAILED");
            response.setMessage("User not found"+"no");
            return response;
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            response.setStatus("FAILED");
            response.setMessage("Wrong password");
            return response;
        }

        response.setStatus("SUCCESS");
        response.setMessage("Login successful");
        response.setRemainingBalance(user.getBalance());

        return response;

    }
    public List<Transaction> getUserTransactions(Integer userId) {
        return transactionRepository.findByUserId(userId);
    }
}
