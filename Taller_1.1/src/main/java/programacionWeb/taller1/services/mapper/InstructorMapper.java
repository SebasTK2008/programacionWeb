package programacionWeb.taller1.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import programacionWeb.taller1.api.dto.InstructorDtos.InstructorCreateRequest;
import programacionWeb.taller1.api.dto.InstructorDtos.InstructorResponse;
import programacionWeb.taller1.entities.Instructor;

@Mapper(componentModel = "spring", uses = {CourseMapper.class})
public interface InstructorMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "courses", ignore = true)
    @Mapping(target = "profile", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Instructor toEntity(InstructorCreateRequest request);

    @Mapping(target = "instructorProfileId", source = "profile.id")
    @Mapping(target = "courses", source = "courses")
    InstructorResponse toResponse(Instructor entity);
  
}
