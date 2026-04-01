package programacionWeb.taller1.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.LessonDtos.LessonRequest;
import programacionWeb.taller1.api.dto.LessonDtos.LessonResponse;
public interface LessonService {
    LessonResponse createLesson(LessonRequest request, UUID courseId);
    void deleteLesson(UUID id);
    LessonResponse getLessonById(UUID id);
    Page<LessonResponse> findByCourseTitleIgnoreCase(String courseTitle, Pageable pageable);
    Page<LessonResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<LessonResponse> findAllLessonsByCourseOrderByOrderIndex(UUID courseId, Pageable pageable);
}
