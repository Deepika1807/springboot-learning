package com.deepika.cshmodule1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope("request")
    public PaymentService paymentService(){
        //any logic
        return new PaymentService();
    }

}
