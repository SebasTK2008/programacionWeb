package programacionWeb.taller1.services.mapper;

import org.mapstruct.*;
import programacionWeb.taller1.api.dto.CourseDtos.*;
import programacionWeb.taller1.entities.Course;

@Mapper (componentModel = "spring")
public interface CourseMapper {
    
    @Mapping(target= "id", ignore = true)
    @Mapping(target= "createdAt", ignore = true)
    @Mapping(target= "updatedAt", ignore = true)
    @Mapping(target = "assessments", ignore = true)  
    @Mapping(target = "enrollments", ignore = true)  
    @Mapping(target = "lessons", ignore = true) 
    @Mapping(target = "instructor", ignore = true)   
    Course toEntity(CourseRequest request);

    @Mapping(target = "instructorId", source = "course.instructor.id")
    CourseResponse toResponse(Course course);   
}
