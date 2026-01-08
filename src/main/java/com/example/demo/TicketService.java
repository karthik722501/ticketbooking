package com.example.demo;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Tickets saveTicket(Tickets ticket) {
        return ticketRepository.save(ticket);
    }

    public List<Tickets> getAllTickets() {
        return ticketRepository.findAll();
    }
}
