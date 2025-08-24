package com.example.ims;

import com.example.ims.controller.ConsoleController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ImsCbApplication implements CommandLineRunner {

    @Autowired
    private ConsoleController consoleController;

    public static void main(String[] args) {
        SpringApplication.run(ImsCbApplication.class, args);
    }

    @Override
    public void run(String... args) {
        consoleController.start();
    }
}
