package dev.studies.tickets.services.events;

import dev.studies.tickets.command.events.inputs.CreateEventCommand;
import dev.studies.tickets.command.events.outputs.EventDTO;
import dev.studies.tickets.config.CacheConfig;
import dev.studies.tickets.mongo.entity.Event;
import dev.studies.tickets.mongo.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;

    @Cacheable(cacheNames = CacheConfig.EVENTS, key = "'all'")
    public List<EventDTO> getAllEvents() {
        log.info("Searching for all events");

        return eventRepository.findAll()
            .stream()
            .map(EventDTO::fromEntity)
            .collect(Collectors.toList());  // Redis can't (de)serialize an ImmutableCollection
    }

    @Cacheable(cacheNames = CacheConfig.EVENTS_BY_ID, unless = "#result == null")
    public Optional<EventDTO> getEventById(String id) {
        log.info("Searching for event with ID: {}", id);

        return eventRepository.findById(id)
            .map(EventDTO::fromEntity);
    }

    @CacheEvict(cacheNames = CacheConfig.EVENTS, allEntries = true)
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
