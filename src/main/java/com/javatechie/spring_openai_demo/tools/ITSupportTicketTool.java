package com.javatechie.spring_openai_demo.tools;

import com.javatechie.spring_openai_demo.entity.SupportTicket;
import com.javatechie.spring_openai_demo.service.SupportTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ITSupportTicketTool {
    private final SupportTicketService supportTicketService;

    @Tool(description = "Create a support ticket with issue description and email")
    public SupportTicket createTicket(
            @ToolParam(description = "Description of the issue") String description,
            @ToolParam(description = "Email of the user") String email
    ) {
       return supportTicketService.createSupportTicket(description, email);
    }

    @Tool(description = "Add a comment to an existing support ticket")
    public String addCommentToTicket(
            @ToolParam(description = "ID of the ticket") Long id,
            @ToolParam(description = "Comment to add") String comment
    ) {
        return supportTicketService.addComment(id, comment);
    }

    @Tool(description = "Escalate an existing support ticket")
    public String escalateTicket(
            @ToolParam(description = "ID of the ticket") Long id
    ) {
        return supportTicketService.escalateTicket(id);
    }

    @Tool(description = "Get details of an existing support ticket")
    public SupportTicket getTicketDetails(
            @ToolParam(description = "ID of the ticket") Long id
    ) {
        return supportTicketService.getTicketDetails(id);
    }

    @Tool(description = "List all support tickets")
    public List<SupportTicket> listAllTickets() {
        return supportTicketService.getAllTickets();
    }

}
