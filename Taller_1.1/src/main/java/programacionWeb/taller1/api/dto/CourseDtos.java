package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public class CourseDtos {
    
    public record CourseResponse(UUID id,String title, String status, boolean active, Instant createdAt, Instant updatedAt, UUID instructorId) implements Serializable{};
    public record CourseRequest(String title, String status, boolean active) implements Serializable{};
}
