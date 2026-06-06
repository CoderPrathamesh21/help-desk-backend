package com.spring.ai.helpdesk.tools;

import com.spring.ai.helpdesk.entity.Priority;
import com.spring.ai.helpdesk.entity.Status;
import com.spring.ai.helpdesk.entity.Ticket;
import com.spring.ai.helpdesk.service.TicketService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TicketDbTool {

    private final TicketService ticketService;

    public TicketDbTool(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    //create ticket tool
    /*@Tool(name = "create_ticket", description = "Create a new ticket in the database")
    public Ticket createTicketTool(@ToolParam(description = "Ticket fields required to create new ticket") Ticket ticket) {
        try {
            System.out.println("Creating ticket: " + ticket);
            return ticketService.createTicket(ticket);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }*/

    @Tool(name = "create_ticket", description = "Create a new ticket in the database")
    public Ticket createTicketTool(
            @ToolParam(description = "Short summary of the issue") String summary,
            @ToolParam(description = "Detailed description of the issue") String description,
            @ToolParam(description = "User email") String email,
            @ToolParam(description = "Priority: LOW, MODERATE, HIGH, URGENT") String priority,
            @ToolParam(description = "Category of issue") String category
    ) {

        Ticket ticket = new Ticket();
        ticket.setSummary(summary);
        ticket.setDescription(description);
        ticket.setEmail(email);
        ticket.setPriority(Priority.valueOf(priority));
        ticket.setCategory(category);
        ticket.setStatus(Status.valueOf("OPEN"));
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());

        System.out.println("Creating ticket: " + ticket);

        return ticketService.createTicket(ticket);
    }

    //update ticket tool
    /*@Tool(name = "update_ticket", description = "Update an existing ticket in the database")
    public Ticket updateTicket(@ToolParam(description = "New ticket details with old ticket id") Ticket ticket) {
        return ticketService.updateTicket(ticket);
    }*/

    @Tool(name = "update_ticket", description = "Update an existing ticket in the database")
    public Ticket updateTicket(
            Long id,
            String description,
            String status
    ) {
        Ticket ticket = ticketService.findById(id);

        if (ticket == null) {
            throw new RuntimeException("Ticket not found");
        }

        ticket.setDescription(description);
        ticket.setStatus(Status.valueOf(status));
        ticket.setUpdatedAt(LocalDateTime.now());

        return ticketService.updateTicket(ticket);
    }

    //get ticket by username
    @Tool(name = "get_ticket_by_username", description = "Get a ticket from the database by username")
    public Ticket getTicketByEmail(String email) {
        return ticketService.findByEmail(email);
    }

    //get current system time
    @Tool(name = "get_current_time", description = "Get the current system time")
    public String getCurrentTime() {
        return String.valueOf(System.currentTimeMillis());
    }
}
