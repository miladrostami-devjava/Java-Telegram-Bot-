package com.bot.config;

import com.bot.bot.TelegramBot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;
import org.telegram.telegrambots.bots.DefaultBotOptions;

@Configuration
public class TelegramConfig {
    private static final Logger logger = LoggerFactory.getLogger(TelegramConfig.class);

    @Bean
    public TelegramBot telegramBot(@Value("${bot.name}") String botName,
                                   @Value("${bot.token}") String botToken,
                                   @Value("${proxy.host:}") String proxyHost,
                                   @Value("${proxy.port:0}") int proxyPort,
                                   @Value("${proxy.type:}") String proxyType) {

        // ⚙️ تنظیمات پیش‌فرض برای اتصال به تلگرام
        // ⚙️ Default settings for connecting to Telegram
        DefaultBotOptions options = new DefaultBotOptions();

        // 🌐 اگر Proxy فعال باشد، تنظیمش کن
        // 🌐 If Proxy is enabled, configure it
        if (proxyHost != null && !proxyHost.isEmpty() && proxyPort > 0) {
            switch (proxyType.toUpperCase()) {
                case "SOCKS", "SOCKS5" -> options.setProxyType(DefaultBotOptions.ProxyType.SOCKS5);
                case "HTTP" -> options.setProxyType(DefaultBotOptions.ProxyType.HTTP);
                default -> options.setProxyType(DefaultBotOptions.ProxyType.NO_PROXY);
            }
            options.setProxyHost(proxyHost);
            options.setProxyPort(proxyPort);
            logger.info("🧩 Proxy enabled: {}:{} ({})", proxyHost, proxyPort, proxyType);
        } else {
            options.setProxyType(DefaultBotOptions.ProxyType.NO_PROXY);
            logger.info("🚫 No proxy configured. Trying direct connection...");
        }

        // ساخت و ثبت ربات
        // Build and register the robot
        TelegramBot bot = new TelegramBot(botName, botToken, options);
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(bot);
            logger.info("✅ Telegram bot registered successfully!");
        } catch (TelegramApiException e) {
            logger.error("❌ Error registering bot: {}", e.getMessage());
        }

        return bot;
    }
}
