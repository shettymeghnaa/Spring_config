package org.example;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org.example")
public class MySpringConfig {
    @Bean
    public String getMessage(){
        return "Hi from Java Annotation Configuration";
    }
    @Bean
    public HelloService getHelloService(String message){
        return new HelloService(message);
    }
//    @Bean
//    public PaymentService getUPI(){
//        return new UPIService();
//    }
//    @Bean PaymentService getCredit(){
//        return new CreditCardService();
//    }
//    @Bean PaymentService getDebit(){
//        return new DebitCardService();
//    }
//    @Bean
//    public ExpenseTracker getEt(@Qualifier("getUPI") PaymentService ps){
//        return new ExpenseTracker(ps);
//    }
}
