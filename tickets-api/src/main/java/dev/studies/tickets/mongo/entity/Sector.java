package dev.studies.tickets.mongo.entity;

import java.math.BigDecimal;
import java.util.List;

public record Sector(
    String name,
    BigDecimal price,
    List<Integer> seats
) {
}
