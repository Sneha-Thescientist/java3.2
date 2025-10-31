package com.example;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.config.BankConfig;
import com.example.service.AccountService;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(BankConfig.class);
        AccountService service = ctx.getBean(AccountService.class);
        service.transferMoney(1, 2, 1000.0);
        System.out.println("Transaction completed successfully.");
        ctx.close();
    }
}
