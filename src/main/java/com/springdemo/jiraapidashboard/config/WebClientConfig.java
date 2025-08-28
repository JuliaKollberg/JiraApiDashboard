package com.springdemo.jiraapidashboard.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${jira.base-url}")
    private String jiraBaseUrl;

    @Value("${jira.username}")
    private String jiraUsername;

    @Value("${jira.api-token}")
    private String jiraApiToken;

    @Bean
    public WebClient jiraWebClient() {
        String basicAuth = java.util.Base64.getEncoder()
                .encodeToString((jiraUsername + ":" + jiraApiToken).getBytes());

        return WebClient.builder()
                .baseUrl(jiraBaseUrl)
                .defaultHeader("Authorization", "Basic " + basicAuth)
                .defaultHeader("Accept", "application/json")
                .build();
    }
}
