package programacionWeb.taller1.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import programacionWeb.taller1.api.dto.StudentDtos.*;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.api.dto.AssessmentDtos.AssessmentResponse;
import programacionWeb.taller1.entities.Assessment;
import programacionWeb.taller1.api.dto.EnrollmentDtos.EnrollmentResponse;
import programacionWeb.taller1.entities.Enrollment;

import java.util.Set;

// Se usa @Mapper(uses = {}) por que nos evita repetir la lógica de mapeo de las entidades relacionadas (evaluaciones e inscripciones)
@Mapper (componentModel = "spring", uses = {EnrollmentMapper.class, AssessmentMapper.class})
public interface StudentMapper {
    @Mapping(target= "id", ignore = true)
    @Mapping(target= "createdAt", ignore = true)
    @Mapping(target= "updatedAt", ignore = true)
    @Mapping(target = "enrollments", ignore = true)   
    @Mapping(target = "assessments", ignore = true) 
    Student toEntity(StudentCreateRequest request);

    @Mapping(target = "enrollments", source = "enrollments")
    @Mapping(target = "assessments", source = "assessments")
    StudentResponse toResponse(Student student);
    Set<EnrollmentResponse> toEnrollmentResponses(Set<Enrollment> enrollments);
    Set<AssessmentResponse> toAssessmentResponses(Set<Assessment> assessments);
}
