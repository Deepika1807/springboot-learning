package com.deepika.cshmodule1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Cshmodule1Application implements CommandLineRunner {

    @Autowired
    final NotificationService notificationServiceObj;//field dependency injection

    public Cshmodule1Application(NotificationService notificationServiceObj) {
        this.notificationServiceObj = notificationServiceObj; // constructor DI - preferred way
    }

    /*@Autowired
    Map<String, NotificationService> notificationServiceMap = new HashMap<>();
    //this will inject all the instances/implementations of "NotificationService"*/

	public static void main(String[] args) {
		SpringApplication.run(Cshmodule1Application.class, args);

	}

    @Override
    public void run(String... args) throws Exception {
        notificationServiceObj.send("hello");

        /*for(var notificationServce: notificationServiceMap.entrySet()){
            System.out.println(notificationServce.getKey());
            notificationServce.getValue().send("Hello");
        }*/
    }
}
