package com.example.voting.controller;

import com.example.voting.model.Candidate;
import com.example.voting.repository.CandidateRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CandidateController {
    private final CandidateRepository repo;
    public CandidateController(CandidateRepository repo) { this.repo = repo; }

    @GetMapping("/candidates")
    public List<Candidate> list() { return repo.findAll(); }

    @PostMapping("/candidates")
    public Candidate create(@RequestBody Candidate c) { return repo.save(c); }

    @PostMapping("/vote/{id}")
    public Candidate vote(@PathVariable Long id) {
        Candidate c = repo.findById(id).orElseThrow();
        c.increment();
        return repo.save(c);
    }
}
