package programacionWeb.taller1.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.LessonDtos.LessonCreateRequest;
import programacionWeb.taller1.api.dto.LessonDtos.LessonResponse;
public interface LessonService {
    LessonResponse createLesson(LessonCreateRequest request, UUID courseId);
    void delete(UUID id);
    LessonResponse getLessonById(UUID id);
    Page<LessonResponse> findByCourseTitleIgnoreCase(String courseTitle, Pageable pageable);
    Page<LessonResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<LessonResponse> findAllLessonsByCourseOrderByOrderIndex(UUID courseId, Pageable pageable);
}
