package com.ulricksakai.helpdesk.service;

import com.ulricksakai.helpdesk.model.Ticket;
import com.ulricksakai.helpdesk.model.User;
import com.ulricksakai.helpdesk.model.enums.TicketStatus;
import com.ulricksakai.helpdesk.model.enums.UserProfile;
import com.ulricksakai.helpdesk.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserService userService;

    public TicketService(TicketRepository ticketRepository, UserService userService) {
        this.ticketRepository = ticketRepository;
        this.userService = userService;
    }

    public Ticket create(String title, String description, Long userId) {
        User user = userService.findById(userId);
        Ticket ticket = new Ticket(title, description, user);
        return ticketRepository.save(ticket);
    }

    public List<Ticket> findByUser(Long userId) {
        User user = userService.findById(userId);
        return ticketRepository.findByCreatedBy(user);
    }

    public Ticket assign(Long ticketId, Long adminId) {
        Ticket ticket = findById(ticketId);
        User admin = userService.findById(adminId);

        ticket.assignTo(admin);
        ticket.updateStatus(TicketStatus.IN_PROGRESS);

        return ticketRepository.save(ticket);
    }

    public Ticket updateStatus(Long ticketId, TicketStatus status, Long userId) {
        Ticket ticket = findById(ticketId);
        User user = userService.findById(userId);

        if (status == TicketStatus.CLOSED && user.getProfile() != UserProfile.ADMIN) {
            throw new RuntimeException("Only ADMIN can close a ticket");
        }

        ticket.updateStatus(status);
        return ticketRepository.save(ticket);
    }

    public Ticket findById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }
}
