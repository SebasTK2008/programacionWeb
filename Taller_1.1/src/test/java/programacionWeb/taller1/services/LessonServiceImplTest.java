package programacionWeb.taller1.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Spy;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import org.springframework.data.domain.PageImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Instant;
import java.util.UUID;
import java.util.Optional;
import java.util.List;

import programacionWeb.taller1.api.dto.LessonDtos;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.LessonRepository;
import programacionWeb.taller1.services.mapper.LessonMapper;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Enrollment;
import programacionWeb.taller1.entities.Lesson;

@ExtendWith(MockitoExtension.class)
public class LessonServiceImplTest {

    @Mock
    private LessonRepository lessonRepository;
    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private LessonServiceImpl lessonService;

    @Spy
    private LessonMapper lessonMapper = Mappers.getMapper(LessonMapper.class);

    @Test
    void shouldCreateLessonAndReturnResponseDto() {
        var lessonId = UUID.randomUUID();
        var courseId = UUID.randomUUID();

        var request = new LessonDtos.LessonRequest("Lesson 1", 1);
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
    
        when(lessonRepository.save(any())).thenAnswer(invocation -> {
            Lesson e = invocation.getArgument(0);
            e.setId(lessonId);
            return e;
        });
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        var response = lessonService.createLesson(request, courseId);

        assertNotNull(response);
        assertEquals(lessonId, response.id());
        assertEquals(request.title(), response.title());
        assertEquals(request.orderIndex(), response.orderIndex());

        verify(lessonRepository).save(any(Lesson.class));
        verify(courseRepository).findById(courseId);
    }

    @Test
    void shouldDelete() {
        var Id = UUID.randomUUID();

        var lesson = Lesson.builder().id(Id).title("Lesson 1").orderIndex(1).build();

        when(lessonRepository.findById(Id)).thenReturn(Optional.of(lesson));

        lessonService.delete(Id);

        verify(lessonRepository).findById(Id);
        verify(lessonRepository).delete(lesson);
    }

    @Test
    void shouldFindAllLessonsByCourseOrderByOrderIndex() {

    }

    @Test
    void shouldFindByCourseTitleIgnoreCase() {

    }

    @Test
    void shouldFindByTitleContainingIgnoreCase() {

    }

    @Test
    void shouldGetLessonById() {

    }
}
