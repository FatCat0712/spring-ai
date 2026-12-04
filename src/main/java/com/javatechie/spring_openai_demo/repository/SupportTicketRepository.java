package com.javatechie.spring_openai_demo.repository;

import com.javatechie.spring_openai_demo.entity.SupportTicket;
import com.javatechie.spring_openai_demo.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, Long> {
    List<SupportTicket> findByStatus(TicketStatus status);
    List<SupportTicket> findByAssignedTo(String assignedTo);

}
