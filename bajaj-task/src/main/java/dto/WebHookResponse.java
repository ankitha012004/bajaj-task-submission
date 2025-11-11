package dto;

public class WebHookResponse {
    package com.example.bajajtask.dto;

    public class WebhookResponse {
        private String webhookURL;
        private String accessToken;

        public String getWebhookURL() { return webhookURL; }
        public void setWebhookURL(String webhookURL) { this.webhookURL = webhookURL; }
        public String getAccessToken() { return accessToken; }
        public void setAccessToken(String accessToken) { this.accessToken = accessToken;}
    }
}
