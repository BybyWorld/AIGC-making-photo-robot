package cn.itcast.star.graph;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class StarGraphApp {
    public static void main(String[] args) {
        SpringApplication.run(StarGraphApp.class, args);

    }
}
