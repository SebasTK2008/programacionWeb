package programacionWeb.taller1.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.LessonDtos.LessonResponse;

public interface LessonService {
    
    LessonResponse createLesson(LessonResponse request, UUID courseId);
    void deleteLesson(String id);
    LessonResponse getLessonById(UUID id);
    Page<LessonResponse> findByCourse_TitleIgnoreCase(String courseTitle, Pageable pageable);
    Page<LessonResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<LessonResponse> findAllLessonsByCourseOrderByOrderIndex(String courseId, Pageable pageable);
}
