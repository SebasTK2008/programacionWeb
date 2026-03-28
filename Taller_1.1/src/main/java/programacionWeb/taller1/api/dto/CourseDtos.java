package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;
import java.time.Instant;

public class CourseDtos {
    public record CourseResponse(UUID id,String title, String status, boolean active, Instant createdAt, Instant updatedAt) implements Serializable{}
}
