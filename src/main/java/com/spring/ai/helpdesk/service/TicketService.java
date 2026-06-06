package com.spring.ai.helpdesk.service;

import com.spring.ai.helpdesk.entity.Ticket;
import com.spring.ai.helpdesk.repository.TicketRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {


    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    //create ticket
    @Transactional
    public Ticket createTicket(Ticket ticket) {
        //ticket.setId(null);
        return ticketRepository.save(ticket);
    }

    /*public Ticket createTicket(Ticket ticket) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }
        return ticketRepository.save(ticket);
    }*/

    //update ticket
    public Ticket updateTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    //get ticket
    public Ticket findById(Long ticketId) {
        return ticketRepository.findById(ticketId).orElse(null);
    }

    //get ticket by username
    public Ticket findByEmail(String email) {
        return ticketRepository.findByEmail(email).orElse(null);
    }

    //get all tickets
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }
}
