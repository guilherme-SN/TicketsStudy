package dev.studies.tickets.command.events.outputs;

import java.time.LocalDateTime;
import java.util.List;
import dev.studies.tickets.mongo.entity.Event;
import dev.studies.tickets.mongo.entity.Sector;

public record EventDTO(
    String id,
    String name,
    String address,
    LocalDateTime date,
    List<Sector> sectors
) {
    public static EventDTO fromEntity(Event event) {
        return new EventDTO(event.getId(), event.getName(), event.getAddress(), event.getDate(), event.getSectors());
    }
}
