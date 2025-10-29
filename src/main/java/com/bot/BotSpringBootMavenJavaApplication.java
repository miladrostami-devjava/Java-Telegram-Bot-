package com.bot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BotSpringBootMavenJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(BotSpringBootMavenJavaApplication.class, args);
		System.out.println("🤖 Telegram bot is running...");

	}

}
