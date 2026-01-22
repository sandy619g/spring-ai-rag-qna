package com.vupico;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AiQnaServiceApplication {

    public static void main(String[] args) {
		SpringApplication.run(AiQnaServiceApplication.class, args);
	}

}
