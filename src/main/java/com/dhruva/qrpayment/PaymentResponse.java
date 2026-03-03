package com.dhruva.qrpayment;

import lombok.Data;

@Data
public class PaymentResponse {

    private String status;
    private String message;
    private Double remainingBalance;
    private Integer transactionId;
}
