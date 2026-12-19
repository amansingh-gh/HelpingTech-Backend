package com.helpdesk.help_desk_backend.Config;

import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.session.DefaultSessionService;
import org.springframework.ai.session.SessionRepository;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.jdbc.JdbcSessionRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public SessionRepository sessionRepository(DataSource dataSource) {
        return JdbcSessionRepository.builder()
                .dataSource(dataSource)
                .build();
    }

    @Bean
    public SessionService sessionService(SessionRepository sessionRepository) {
        return DefaultSessionService.builder()
                .sessionRepository(sessionRepository)
                .build();
    }

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder,
            SessionService sessionService) {

        List<Advisor> advisors = new ArrayList<>();
        advisors.add(new SimpleLoggerAdvisor());
        advisors.addAll(SessionAdvisors.builder(sessionService).build());

        return builder
                .defaultAdvisors(advisors)
                .defaultSystem("You are a helpful helpdesk assistant.")
                .build();
    }
}