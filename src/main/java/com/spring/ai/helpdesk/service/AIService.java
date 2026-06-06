package com.spring.ai.helpdesk.service;

import com.spring.ai.helpdesk.tools.TicketDbTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;
import reactor.core.publisher.Flux;

@Service
public class AIService {

    private final ChatClient chatClient;
    private final TicketDbTool ticketDbTool;

    @Value("classpath:/helpdesk-system.st")
    private Resource systemPromptResource;

    public AIService(ChatClient chatClient, TicketDbTool ticketDbTool) {
        this.chatClient = chatClient;
        this.ticketDbTool = ticketDbTool;
    }

    public String getResponseFromAssistant(String query, String conversationId) {
        return this.chatClient.prompt()
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, conversationId))
                .tools(ticketDbTool)
                .system(systemPromptResource)
                .user(query)
                .call()
                .content();

    }

    public Flux<String> streamResponseFromAssistant(String query, String conversationId) {
        return this.chatClient.prompt()
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID, conversationId))
                .tools(ticketDbTool)
                .system(systemPromptResource)
                .user(query)
                .stream()
                .content();
    }
}
