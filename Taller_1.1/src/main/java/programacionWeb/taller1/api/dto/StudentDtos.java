package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;
import java.util.Set;

import programacionWeb.taller1.api.dto.AssessmentDtos.AssessmentResponse;
import programacionWeb.taller1.api.dto.EnrollmentDtos.EnrollmentResponse;

public class StudentDtos {
    public record StudentResponse(UUID id, String fullName, String email, Instant createdAt, Instant updatedAt, Set<AssessmentResponse> assessments, Set<EnrollmentResponse> enrollments) implements Serializable{}
    public record StudentCreateRequest(String fullName, String email) implements Serializable{}
}


