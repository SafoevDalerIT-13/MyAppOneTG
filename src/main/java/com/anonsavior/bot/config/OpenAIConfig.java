package com.anonsavior.bot.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "openai")
public class OpenAIConfig {
    private Api api = new Api();
    private Model model = new Model();
    private Moderation moderation = new Moderation();

    @Data
    public static class Api {
        private String key;
        private String url;
    }

    @Data
    public static class Model {
        private String chat;
        private String whisper;
    }

    @Data
    public static class Moderation {
        private boolean enabled = true;
        private double threshold = 0.8;
    }
}