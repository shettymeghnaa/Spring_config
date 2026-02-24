package org.example;

import org.springframework.stereotype.Component;


@Component(value = "dc")

public class DebitCardService implements PaymentService{
    @Override
    public void pay(double amount) {
        System.out.println("Payed with Debit Card");
    }
}
