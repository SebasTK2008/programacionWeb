package programacionWeb.taller1.entities.dto;

import java.util.UUID;

public record CourseEnrollmentStats (
    UUID courseId,
    String courseTitle,
    Long enrollmentCount
) {}
