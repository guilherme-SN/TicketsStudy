package dev.studies.tickets.mongo.entity;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
