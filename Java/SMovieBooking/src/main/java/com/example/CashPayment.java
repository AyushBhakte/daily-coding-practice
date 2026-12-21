package com.example;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class CashPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Cash Payment....");
        System.out.println("Amount Paid Through Cash is: Rs " + amount);
    }
}