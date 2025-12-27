package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;

@Service
public class TicketService {
    private final TicketRepo repo;

    public TicketService(TicketRepo repo){
        this.repo=repo;
    }
    public Ticket getTicketById(Long ticketId){
        return repo.findById(ticketId).orElse(null);
    }
}
