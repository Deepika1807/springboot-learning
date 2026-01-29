package com.deepika.cshmodule1.impl;

import com.deepika.cshmodule1.NotificationService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotifiationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("email sending..." + message);
    }
}
