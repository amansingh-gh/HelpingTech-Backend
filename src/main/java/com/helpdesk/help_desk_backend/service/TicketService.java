package com.helpdesk.help_desk_backend.service;

import com.helpdesk.help_desk_backend.entity.Ticket;
import com.helpdesk.help_desk_backend.repository.TicketRepository;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

//    create ticket
    @Transactional
    public Ticket createTicket(Ticket ticket){
        ticket.setId(null);
        return ticketRepository.save(ticket);
    }

//    update ticket
    @Transactional
    public Ticket updateTicket(Ticket ticket){
        return ticketRepository.save(ticket);
    }

//    get ticket
    public Ticket getTicket(Long ticketId){
        return ticketRepository.findById(ticketId).orElse(null);
    }

//    get ticket by email
    public Ticket getTicketByEmail(String email){
        return ticketRepository.findByEmail(email).orElse(null);
    }

//    safe delete ticket
    @Transactional
    public void safeDeleteTicket(Long ticketId){
        Ticket ticket = ticketRepository.findById(ticketId).orElseThrow(()->new RuntimeException("Ticket not found"));
        ticket.setDeleted(true);
        ticketRepository.save(ticket);
    }
}