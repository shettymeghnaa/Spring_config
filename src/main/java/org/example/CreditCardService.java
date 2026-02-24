package org.example;

import org.springframework.stereotype.Component;

@Component(value = "cc")

public class CreditCardService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payed with Credit card");
    }
}
