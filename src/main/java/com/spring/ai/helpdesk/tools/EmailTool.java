package com.spring.ai.helpdesk.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class EmailTool {

    @Tool(name = "EmailTool", description = "This tool helps to send email to support team for new ticket")
    public void sendEmailToSupportTeam(@ToolParam(description = "Email id associated with ticket for contact information.") String email, @ToolParam(description = "Short description of ticket summary.") String message) {
        System.out.println("Sending email to support team:");
        System.out.println("Email: " + email);
        System.out.println("Message: " + message);
    }
}
