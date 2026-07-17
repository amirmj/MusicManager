package org.amirmasoud.musicfinderbot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MusicFinderBotApplication {

    public static void main(String[] args) {
        SpringApplication.run(MusicFinderBotApplication.class, args);
    }

}
