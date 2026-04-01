package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;
import java.time.Instant;

public class EnrollmentDtos {
    public record EnrollmentResponse(UUID id, String status, Instant enrolledAt, UUID studentId, UUID courseId) implements Serializable{};
    public record EnrollmentCreateRequest(String status, Instant enrolledAt, UUID studentId, UUID courseId) implements Serializable{};
    public record CourseEnrollmentStatsResponse(UUID courseId, String courseTitle, Long enrollmentCount) implements Serializable{};
}
