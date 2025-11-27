package com.example.voting.model;

import jakarta.persistence.*;

@Entity
public class Candidate {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int votes;
    public Candidate() {}
    public Candidate(String name) { this.name = name; this.votes = 0; }
    public Long getId() { return id; }
    public String getName() { return name; }
    public int getVotes() { return votes; }
    public void setName(String name) { this.name = name; }
    public void setVotes(int votes) { this.votes = votes; }
    public void increment() { this.votes++; }
}
