package com.example.logement_history_service.repositories;

import com.example.logement_history_service.entities.LogementHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LogementHistoryRepository extends JpaRepository<LogementHistory, Long> {

    List<LogementHistory> findByReferenceOrderByDateEventAsc(int reference);
}
