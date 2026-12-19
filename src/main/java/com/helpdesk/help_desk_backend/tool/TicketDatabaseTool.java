package com.helpdesk.help_desk_backend.tool;

import com.helpdesk.help_desk_backend.entity.Ticket;
import com.helpdesk.help_desk_backend.service.TicketService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketDatabaseTool {
    private final TicketService ticketService;

    //     Create ticket using llm
    @Tool(description = "This tool is used to create a new ticket in database.")
    public Ticket createTicketTool(@ToolParam(description = "This field required to create a new ticket") Ticket ticket) {
        try {
            System.out.println("Going to create ticket");
            System.out.println(ticket);
            return ticketService.createTicket(ticket);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //     get ticket using llm
    @Tool(description = "This tool used to fetch the tickets by email")
    public Ticket getTicketByEmailId(@ToolParam(description = "Fetch the ticket by email") String email) {
        return ticketService.getTicketByEmail(email);
    }

    //     update the ticket using llm
    @Tool(description = "This tool help to update the ticket")
    public Ticket updateTicket(@ToolParam(description = "update new ticket details with older one") Ticket ticket) {
        return ticketService.updateTicket(ticket);
    }

}
