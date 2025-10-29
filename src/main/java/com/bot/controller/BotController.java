package com.bot.controller;

import com.bot.bot.TelegramBot;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BotController {

    private final TelegramBot telegramBot;

    public BotController(TelegramBot telegramBot) {
        this.telegramBot = telegramBot;
    }

    @GetMapping("/send-test")
    public String sendTestMessage() {
        try {
            telegramBot.execute(
                    new org.telegram.telegrambots.meta.api.methods.send.SendMessage("YOUR_CHAT_ID", "Test message from Spring Boot ✅")
            );
            return "Message sent successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
