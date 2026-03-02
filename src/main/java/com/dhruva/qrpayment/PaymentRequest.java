package com.dhruva.qrpayment;
import lombok.Data;

@Data
public class PaymentRequest {
    private Integer userId;
    private String password;
    private Double amount;
}

