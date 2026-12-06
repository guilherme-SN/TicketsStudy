package dev.studies.tickets.mongo.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("events")
public class Event {
    @Id
    private String id;
    private String name;
    private String address;
    private LocalDateTime date;
    private List<Sector> sectors;
}
