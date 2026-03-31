package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public class AssessmentDtos {
    public record AssessmentCreateRequest(@NotBlank String type, int score, Instant takenAt) implements Serializable{}
    public record AssessmentResponse(UUID id, String type, int score, Instant takenAt, UUID studentId, UUID courseId) implements Serializable{}
}
