package com.deepika.cshmodule1.impl;

import com.deepika.cshmodule1.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
@Qualifier("emailnotif")
//@ConditionalOnProperty(name = "notification.type", havingValue = "email")
public class EmailNotifiationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("email sending..." + message);
    }
}
