package com.bot.bot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class TelegramBot extends TelegramLongPollingBot {

    private static final Logger logger = LoggerFactory.getLogger(TelegramBot.class);
    private final String botName;

    public TelegramBot(String botName, String botToken, DefaultBotOptions options) {
        super(options, botToken);
        this.botName = botName;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String chatId = update.getMessage().getChatId().toString();
            String messageText = update.getMessage().getText();
            logger.info("📩 Received from {}: {}", chatId, messageText);

            String reply = switch (messageText) {
                case "/start" -> "Hello world 👋 I'm your Java bot!";
                default -> "You said: " + messageText;
            };

            try {
                execute(new SendMessage(chatId, reply));
            } catch (TelegramApiException e) {
                logger.error("❌ Error sending message: {}", e.getMessage());
            }
        }
    }

    @Override
    public String getBotUsername() {
        return botName;
    }
}
