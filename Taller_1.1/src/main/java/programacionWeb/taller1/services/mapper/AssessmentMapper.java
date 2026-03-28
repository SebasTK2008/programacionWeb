package programacionWeb.taller1.services.mapper;

import org.mapstruct.*;
import programacionWeb.taller1.api.dto.AssessmentDtos.*;
import programacionWeb.taller1.entities.Assessment;

@Mapper(componentModel = "spring")
public interface AssessmentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    @Mapping(target = "course", ignore = true)
    Assessment toEntity(AssessmentCreateRequest request);

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "courseId", source = "course.id")
    AssessmentResponse toResponse(Assessment assessment);
}
