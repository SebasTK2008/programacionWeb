package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;
import java.time.Instant;

public class StudentDtos {
    public record StudentResponse(UUID id, String fullName, String email, Instant createdAt, Instant updatedAt) implements Serializable{}
}
