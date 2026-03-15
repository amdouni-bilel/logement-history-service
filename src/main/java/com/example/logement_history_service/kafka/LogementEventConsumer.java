package com.example.logement_history_service.kafka;

import com.example.logement_history_service.entities.LogementHistory;
import com.example.logement_history_service.events.LogementEvent;
import com.example.logement_history_service.repositories.LogementHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogementEventConsumer {

    private final LogementHistoryRepository repository;

    @KafkaListener(
            topics = "logement-events",
            groupId = "logement-history-group"
    )
    public void consume(LogementEvent event) {
        System.out.println("➡️ Event reçu : " + event);

        LogementHistory history = new LogementHistory();
        history.setEventType(event.getType());
        history.setReference(Integer.parseInt(event.getReference()));
        history.setAdresse(event.getAdresse());
        history.setDelegation(event.getDelegation());
        history.setGouvernorat(event.getGouvernorat());
        history.setTypeLogement(event.getTypeLogement());
        history.setDescription(event.getDescription());
        history.setPrix(event.getPrix());
        history.setDateEvent(event.getDateEvent());

        repository.save(history);
    }
}
