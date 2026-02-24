package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(MySpringConfig.class);
//        HelloService hs = (HelloService) context.getBean("getHelloService");
//        hs.sayHello();
        ExpenseTracker Et = context.getBean(ExpenseTracker.class);
        Et.recharge(7000);
        Et.bill(600);

        NotificationManager nm =context.getBean(NotificationManager.class);
        nm.Alert("important");
        nm.Success("transaction successful");
    }
}