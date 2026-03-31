package programacionWeb.taller1.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import programacionWeb.taller1.api.dto.StudentDtos.*;
import programacionWeb.taller1.api.dto.StudentDtos.StudentRequest;
import programacionWeb.taller1.api.dto.StudentDtos.StudentResponse;
import programacionWeb.taller1.entities.Student;

@Mapper (componentModel = "spring")
public interface StudentMapper {

    @Mapping(target= "id", ignore = true)
    @Mapping(target= "createdAt", ignore = true)
    @Mapping(target= "updatedAt", ignore = true)
    @Mapping(target = "enrollments", ignore = true)   
    @Mapping(target = "assessments", ignore = true) 
    Student toEntity(StudentRequest request);


    StudentResponse toResponse(Student student);
    
}
