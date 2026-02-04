package com.ulricksakai.helpdesk.repository;

import com.ulricksakai.helpdesk.model.Comment;
import com.ulricksakai.helpdesk.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByTicket(Ticket ticket);
}
