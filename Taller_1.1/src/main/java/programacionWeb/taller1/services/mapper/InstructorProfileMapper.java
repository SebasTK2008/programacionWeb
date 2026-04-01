package programacionWeb.taller1.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import programacionWeb.taller1.api.dto.InstructorProfileDtos.InstructorProfileCreateRequest;
import programacionWeb.taller1.api.dto.InstructorProfileDtos.InstructorProfileResponse;
import programacionWeb.taller1.entities.InstructorProfile;

@Mapper(componentModel = "spring")
public interface InstructorProfileMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "instructor", ignore= true)
    InstructorProfile toEntity(InstructorProfileCreateRequest request);

    @Mapping(target = "instructorId", source = "instructor.id")
    InstructorProfileResponse toResponse(InstructorProfile entity);
}
