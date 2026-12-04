package com.javatechie.spring_openai_demo.service;

import com.javatechie.spring_openai_demo.entity.Priority;
import com.javatechie.spring_openai_demo.entity.SupportTicket;
import com.javatechie.spring_openai_demo.entity.TicketStatus;
import com.javatechie.spring_openai_demo.repository.SupportTicketRepository;
import com.javatechie.spring_openai_demo.util.TicketHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupportTicketService {
    private final SupportTicketRepository ticketRepository;

    // Create a new support ticket based on the description and customer email
    public SupportTicket createSupportTicket(String description, String email){
        SupportTicket ticket = new SupportTicket();
        ticket.setTitle(TicketHelper.generateTitle(description));
        ticket.setCustomerEmail(email);
        ticket.setPriority(TicketHelper.detectPriority(description));
        ticket.setCategory(TicketHelper.detectCategory(description));
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setAssignedTo(TicketHelper.assignEngineer(ticket.getCategory()));
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setUpdatedAt(LocalDateTime.now());
        ticket.setSlaDeadline(TicketHelper.calculateSLA(ticket.getPriority()));
        return ticketRepository.save(ticket);
    }

    // Get details of a support ticket by its ID
    public SupportTicket getTicketDetails(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    // Escalate a support ticket to HIGH priority
    public String escalateTicket(Long id) {
        SupportTicket ticket = getTicketDetails(id);
        ticket.setIsEscalated(true);
        ticket.setPriority(Priority.HIGH);
        ticket.setUpdatedAt(LocalDateTime.now());
        ticketRepository.save(ticket);
        return "Ticket " + id + " escalated to HIGH priority";
    }

    // Add a comment to a support ticket
    public String addComment(Long id, String comment) {
        SupportTicket ticket = getTicketDetails(id);
        ticket.getComments().add(comment);
        ticket.setUpdatedAt(LocalDateTime.now());
        ticketRepository.save(ticket);
        return "Comment added to Ticket " + id;
    }

    // Get all support tickets
    public List<SupportTicket> getAllTickets() {
        return ticketRepository.findAll();
    }
}
