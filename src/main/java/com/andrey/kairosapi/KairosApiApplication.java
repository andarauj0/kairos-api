package com.andrey.kairosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KairosApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                KairosApiApplication.class,
                args
        );
    }

}
