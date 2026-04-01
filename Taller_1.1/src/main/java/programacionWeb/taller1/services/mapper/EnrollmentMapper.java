package programacionWeb.taller1.services.mapper;

import org.mapstruct.*;
import programacionWeb.taller1.api.dto.EnrollmentDtos.*;
import programacionWeb.taller1.entities.Enrollment;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "course", ignore = true)
    Enrollment toEntity(EnrollmentCreateRequest request);

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "courseId", source = "course.id")
    EnrollmentResponse toResponse(Enrollment enrollment);
}
