package com.example.logement_history_service.controllers;

import com.example.logement_history_service.entities.LogementHistory;
import com.example.logement_history_service.repositories.LogementHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/history/logements")
@RequiredArgsConstructor
public class LogementHistoryController {

    private final LogementHistoryRepository repository;

    @GetMapping("/{reference}")
    public List<LogementHistory> getHistory(@PathVariable int reference) {
        return repository.findByReferenceOrderByDateEventAsc(reference);
    }
}
