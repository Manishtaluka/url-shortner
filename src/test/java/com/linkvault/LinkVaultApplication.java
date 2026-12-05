package com.linkvault;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LinkVaultApplication {

    public static void main(String[] args) {

        // Force JVM timezone to UTC
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        System.out.println(
                "Current JVM TimeZone: "
                        + TimeZone.getDefault().getID());

        SpringApplication.run(
                LinkVaultApplication.class,
                args
        );
    }
}