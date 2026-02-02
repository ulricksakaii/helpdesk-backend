package com.ulricksakai.helpdesk.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String text;

    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    private ticket ticket;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private user author;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected comment() {}

    public comment(String text, ticket ticket, user author) {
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
    public ticket getTicket() {
    	return ticket; 
    }
    public user getAuthor() {
    	return author; 
    }
    public LocalDateTime getCreatedAt() {
    	return createdAt; 
    }
}
