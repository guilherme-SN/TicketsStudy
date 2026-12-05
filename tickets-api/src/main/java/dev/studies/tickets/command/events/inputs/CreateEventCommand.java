package dev.studies.tickets.command.events.inputs;

import java.time.LocalDateTime;
import java.util.List;
import dev.studies.tickets.mongo.entity.Sector;

public record CreateEventCommand(
    String name,
    String address,
    LocalDateTime date,
    List<Sector> sectors
) {
}
