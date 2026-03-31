package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

public class StudentDtos {
    public record StudentResponse(UUID id, String fullName, String email, Instant createdAt, Instant updatedAt) implements Serializable{}
    public record StudentRequest(String fullName, String email) implements Serializable{}
}


