package dev.studies.tickets.command.events.inputs;

import dev.studies.tickets.mongo.entity.Sector;

import java.time.LocalDateTime;
import java.util.List;

public record CreateEventCommand(
    String name,
    String address,
    LocalDateTime date,
    List<Sector> sectors
) {
}
