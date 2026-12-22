package com.innovatehive.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class InternshipPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(InternshipPortalApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void printLinks() {
        System.out.println("\n>>> App is ready");
        System.out.println(">>> Login:    http://localhost:8080/login.html");
        System.out.println(">>> Register: http://localhost:8080/register.html\n");
    }
}
