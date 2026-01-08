package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("ticket", new Tickets());
        return "index";
    }

    @PostMapping("/bookTicket")
    public String bookTicket(@ModelAttribute Tickets ticket, Model model) {
        ticketService.saveTicket(ticket);
        model.addAttribute("ticketsList", ticketService.getAllTickets());
        return "tickets";
    }

    @GetMapping("/tickets")
    public String listTickets(Model model) {
        model.addAttribute("ticketsList", ticketService.getAllTickets());
        return "tickets";
    }
}
