package programacionWeb.taller1.services.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import programacionWeb.taller1.api.dto.LessonDtos.*;
import programacionWeb.taller1.entities.Lesson;

@Mapper (componentModel = "spring")
public interface LessonMapper {
    @Mapping(target = "id", ignore= true)
    @Mapping(target = "course", ignore= true)
    Lesson toEntity(LessonCreateRequest request);


    @Mapping(target = "courseId", source = "course.id")
    LessonResponse toResponse(Lesson lesson);
}


