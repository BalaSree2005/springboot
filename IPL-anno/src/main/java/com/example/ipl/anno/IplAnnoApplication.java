package com.example.ipl.anno;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example.ipl.anno")
public class IplAnnoApplication {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(IplAnnoApplication.class);

        PlayerService service = context.getBean(PlayerService.class);
        service.runMenu();
    }
}
