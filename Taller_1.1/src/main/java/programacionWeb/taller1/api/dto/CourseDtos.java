package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;
import java.util.Set;
import programacionWeb.taller1.api.dto.AssessmentDtos.AssessmentResponse;
import programacionWeb.taller1.api.dto.EnrollmentDtos.EnrollmentResponse;
import programacionWeb.taller1.api.dto.LessonDtos.LessonResponse;

public class CourseDtos {
    public record CourseResponse(UUID id,String title, String status, boolean active, Instant createdAt, Instant updatedAt, UUID instructorId, Set<AssessmentResponse> assessments, Set<EnrollmentResponse> enrollments, Set<LessonResponse> lessons) implements Serializable{};
    public record CourseCreateRequest(String title, String status, boolean active) implements Serializable{};
}
