package programacionWeb.taller1.api.dto;

import java.io.Serializable;
import java.util.Set;
import java.util.UUID;

import programacionWeb.taller1.api.dto.CourseDtos.CourseResponse;

public class InstructorDtos {
    
    public record InstructorCreateRequest(String email, String fullName) implements Serializable{};
    public record InstructorResponse(UUID id, String email, String fullName,  Set<CourseResponse> courses, UUID instructorProfileId ) implements Serializable{};
}
