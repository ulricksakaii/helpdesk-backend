package com.ulricksakai.helpdesk.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String text;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Comment() {}

    public Comment(String text, Ticket ticket, User author) {
        this.text = text;
        this.ticket = ticket;
        this.author = author;
        this.createdAt = LocalDateTime.now();
    }

    //Getters & Setters
    public Long getId() { 
    	return id; 
    }
    public String getText() {
    	return text; 
    }
    public Ticket getTicket() {
    	return ticket; 
    }
    public User getAuthor() {
    	return author; 
    }
    public LocalDateTime getCreatedAt() {
    	return createdAt; 
    }
}
