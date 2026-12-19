package com.helpdesk.help_desk_backend.tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class EmailTool {
    @Tool(description = "This tool helps to send email to support team regarding new ticket")
    public void sendEmailToSupportTeam(@ToolParam(description = "Email id associated with ticket for conversation") String email, @ToolParam(description = "Short description of message") String message) {
        System.out.println("Going to send email to the support team");
        System.out.println("Email id: " + email);
        System.out.println("Message: " + message);
    }
}
