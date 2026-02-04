package com.ulricksakai.helpdesk.service;

import com.ulricksakai.helpdesk.model.Comment;
import com.ulricksakai.helpdesk.model.Ticket;
import com.ulricksakai.helpdesk.model.User;
import com.ulricksakai.helpdesk.repository.CommentRepository;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final TicketService ticketService;
    private final UserService userService;

    public CommentService(CommentRepository commentRepository, TicketService ticketService, UserService userService) {
        this.commentRepository = commentRepository;
        this.ticketService = ticketService;
        this.userService = userService;
    }

    public Comment addComment(Long ticketId, Long userId, String text) {
        Ticket ticket = ticketService.findById(ticketId);
        User user = userService.findById(userId);

        Comment comment = new Comment(text, ticket, user);
        return commentRepository.save(comment);
    }
}
