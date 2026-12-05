package dev.studies.tickets.services.events;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import dev.studies.tickets.command.events.inputs.CreateEventCommand;
import dev.studies.tickets.command.events.outputs.EventDTO;
import dev.studies.tickets.mongo.entity.Event;
import dev.studies.tickets.mongo.repository.EventRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll()
            .stream()
            .map(EventDTO::fromEntity)
            .toList();
    }

    public Optional<EventDTO> getEventById(String id) {
        return eventRepository.findById(id)
            .map(EventDTO::fromEntity);
    }

    public EventDTO create(CreateEventCommand command) {
        Event event = Event.builder()
            .name(command.name())
            .address(command.address())
            .date(command.date())
            .sectors(command.sectors())
            .build();

        Event savedEvent = eventRepository.save(event);

        return EventDTO.fromEntity(savedEvent);
    }
}
