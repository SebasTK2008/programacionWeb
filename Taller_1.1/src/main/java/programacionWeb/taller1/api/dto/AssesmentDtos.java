package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.UUID;
import java.time.Instant;

public class AssesmentDtos {
    public record AssesmentResponse(UUID id, String type, int score, Instant takenAt, StudentDtos.StudentResponse student, CourseDtos.CourseResponse course) implements Serializable{}
}
