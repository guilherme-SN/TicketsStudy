package dev.studies.tickets.mongo.repository;

import dev.studies.tickets.mongo.entity.Event;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event, String> {
}
