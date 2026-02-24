package org.example;

import org.springframework.stereotype.Component;

@Component(value = "upi")
public class UPIService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payed with UPI");
    }
}
