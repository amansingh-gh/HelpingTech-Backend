package com.helpdesk.help_desk_backend.service;

import com.helpdesk.help_desk_backend.tool.EmailTool;
import com.helpdesk.help_desk_backend.tool.TicketDatabaseTool;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
@Getter
@Setter
public class AiService {
    private final ChatClient chatClient;
    private final TicketDatabaseTool ticketDatabaseTool;
    private final EmailTool emailTool;

    @Value("classpath:/helpdesk-system.st")
    private Resource systemFileResource;

    public String getResponseFromAssistant(String query, @RequestBody String sessionId){
        return this.chatClient
                .prompt()
                .system(systemFileResource)
                .tools(ticketDatabaseTool,emailTool)
                .user(query)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
    }

    public Flux<String> streamResponseFromAssistant(String query, @RequestBody String sessionId){
        return this.chatClient
                .prompt()
                .system(systemFileResource)
                .tools(ticketDatabaseTool,emailTool)
                .user(query)
                .advisors(SessionAdvisors.session(sessionId))
                .stream().content();
        }

}