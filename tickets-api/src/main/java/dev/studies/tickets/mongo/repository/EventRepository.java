package dev.studies.tickets.mongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import dev.studies.tickets.mongo.entity.Event;

public interface EventRepository extends MongoRepository<Event, String> {
}
