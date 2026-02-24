package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class ExpenseTracker {
    PaymentService ps;

    public ExpenseTracker(@Qualifier("cc") PaymentService ps) {
        this.ps = ps;
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }
    public void recharge(double amount){
        System.out.println("recharged amount of "+ amount);
        ps.pay(amount);
    }
    public void bill(double amount){
        System.out.println("payed bills of amount"+ amount);
        ps.pay(amount);
    }
}
