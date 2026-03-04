package com.dhruva.qrpayment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class QrpaymentApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(QrpaymentApplication.class, args);
//this is the
        BCryptPasswordEncoder encoder = context.getBean(BCryptPasswordEncoder.class);
    }
}