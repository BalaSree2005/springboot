package com.example.ipl;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class PlayerServiceImpl {
    public static void main(String[] args) {
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        PlayerService playerService = (PlayerService) context.getBean("playerService");

        // Start the interactive menu
        playerService.runMenu();
    }
}
