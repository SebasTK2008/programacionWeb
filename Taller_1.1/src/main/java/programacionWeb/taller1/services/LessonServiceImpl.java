package programacionWeb.taller1.services;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import programacionWeb.taller1.api.dto.LessonDtos.LessonCreateRequest;
import programacionWeb.taller1.api.dto.LessonDtos.LessonResponse;
import programacionWeb.taller1.entities.Lesson;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.LessonRepository;
import programacionWeb.taller1.services.mapper.LessonMapper;
import programacionWeb.taller1.entities.Course;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonMapper lessonMapper;
    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public LessonResponse createLesson(LessonCreateRequest request, UUID courseId) {
        Lesson lesson = lessonMapper.toEntity(request);
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
        
        lesson.setCourse(course);

        Lesson saved = lessonRepository.save(lesson);
        return lessonMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        var lesson = lessonRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Lección no encontrada"));
        lessonRepository.delete(lesson);
    }

    @Override
    @Transactional(readOnly = true)
    public LessonResponse getLessonById(UUID id) {
        Lesson lesson = lessonRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Lección no encontrada"));

        return lessonMapper.toResponse(lesson);
    }

    @Override
   @Transactional(readOnly = true)
    public Page<LessonResponse> findByCourseTitleIgnoreCase(String courseTitle, Pageable pageable) {
        return lessonRepository.findByCourse_TitleIgnoreCase(courseTitle, pageable)
                .map(lessonMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LessonResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable) {
        return lessonRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(lessonMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LessonResponse> findAllLessonsByCourseOrderByOrderIndex(UUID courseId, Pageable pageable) {
        return lessonRepository.findAllLessonsByCourseOrderByOrderIndex(courseId, pageable)
                .map(lessonMapper::toResponse);
    }
    
}
