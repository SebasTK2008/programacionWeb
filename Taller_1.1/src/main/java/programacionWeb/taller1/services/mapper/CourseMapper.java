package programacionWeb.taller1.services.mapper;

import org.mapstruct.*;
import programacionWeb.taller1.api.dto.CourseDtos.*;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.api.dto.AssessmentDtos.*;
import programacionWeb.taller1.entities.Assessment;
import programacionWeb.taller1.api.dto.EnrollmentDtos.*;
import programacionWeb.taller1.entities.Enrollment;
import programacionWeb.taller1.api.dto.LessonDtos.*;
import programacionWeb.taller1.entities.Lesson;
import java.util.Set;

// Se usa @Mapper(uses = {}) por que nos evita repetir la lógica de mapeo de las entidades relacionadas (cursos y estudiantes)
@Mapper (componentModel = "spring", uses = {AssessmentMapper.class, EnrollmentMapper.class, LessonMapper.class})
public interface CourseMapper {
    @Mapping(target= "id", ignore = true)
    @Mapping(target= "createdAt", ignore = true)
    @Mapping(target= "updatedAt", ignore = true)
    @Mapping(target = "assessments", ignore = true)  
    @Mapping(target = "enrollments", ignore = true)  
    @Mapping(target = "lessons", ignore = true) 
    @Mapping(target = "instructor", ignore = true)   
    Course toEntity(CourseCreateRequest request);

    @Mapping(target = "instructorId", source = "instructor.id")
    @Mapping(target = "assessments", source = "assessments")
    @Mapping(target = "enrollments", source = "enrollments")
    @Mapping(target = "lessons", source = "lessons")
    CourseResponse toResponse(Course course);
    Set<AssessmentResponse> toAssessmentResponses(Set<Assessment> assessments);
    Set<EnrollmentResponse> toEnrollmentResponses(Set<Enrollment> enrollments);
    Set<LessonResponse> toLessonResponses(Set<Lesson> lessons);
}
