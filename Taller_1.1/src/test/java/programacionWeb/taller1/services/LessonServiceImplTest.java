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
        assertEquals(courseId, response.courseId());

        verify(lessonRepository).save(any(Lesson.class));
        verify(courseRepository).findById(courseId);
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();

        var lesson = Lesson.builder().id(id).title("Lesson 1").orderIndex(1).build();

        when(lessonRepository.findById(id)).thenReturn(Optional.of(lesson));

        lessonService.delete(id);

        verify(lessonRepository).findById(id);
        verify(lessonRepository).delete(lesson);
    }

    @Test
    void shouldFindAllLessonsByCourseOrderByOrderIndex() {
        var pageable = PageRequest.of(0, 10);
        
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var lesson1 = Lesson.builder().id(UUID.randomUUID()).title("Lesson 1").orderIndex(1).course(course).build();
        var lesson2 = Lesson.builder().id(UUID.randomUUID()).title("Lesson 2").orderIndex(2).course(course).build();
        var lesson3 = Lesson.builder().id(UUID.randomUUID()).title("Lesson 3").orderIndex(3).course(course).build();

        var page = new PageImpl<>(List.of(lesson1, lesson2, lesson3), pageable, 3);

        when(lessonRepository.findAllLessonsByCourseOrderByOrderIndex(course.getId(), pageable)).thenReturn(page);

        var response = lessonService.findAllLessonsByCourseOrderByOrderIndex(course.getId(), pageable);

        assertNotNull(response);
        assertEquals(3, response.getTotalElements());
        assertEquals("Lesson 1", response.getContent().get(0).title());
        assertEquals(1, response.getContent().get(0).orderIndex());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals("Lesson 2", response.getContent().get(1).title());
        assertEquals(2, response.getContent().get(1).orderIndex());
        assertEquals(course.getId(), response.getContent().get(1).courseId());
        assertEquals("Lesson 3", response.getContent().get(2).title());
        assertEquals(3, response.getContent().get(2).orderIndex());
        assertEquals(course.getId(), response.getContent().get(2).courseId());

        verify(lessonRepository).findAllLessonsByCourseOrderByOrderIndex(course.getId(), pageable);
    }

    @Test
    void shouldFindByCourseTitleIgnoreCase() {
        var pageable = PageRequest.of(0, 10);

        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var lesson = Lesson.builder().id(UUID.randomUUID()).title("Lesson 1").orderIndex(1).course(course).build();

        var page = new PageImpl<>(List.of(lesson), pageable, 1);

        when(lessonRepository.findByCourse_TitleIgnoreCase("math 1", pageable)).thenReturn(page);

        var response = lessonService.findByCourseTitleIgnoreCase("math 1", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals("Lesson 1", response.getContent().get(0).title());
        assertEquals(1, response.getContent().get(0).orderIndex());
        assertEquals(course.getId(), response.getContent().get(0).courseId());

        verify(lessonRepository).findByCourse_TitleIgnoreCase("math 1", pageable);
    }

    @Test
    void shouldFindByTitleContainingIgnoreCase() {
        var pageable = PageRequest.of(0, 10);

        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var lesson = Lesson.builder().id(UUID.randomUUID()).title("Lesson 1").orderIndex(1).course(course).build();

        var page = new PageImpl<>(List.of(lesson), pageable, 1);

        when(lessonRepository.findByTitleContainingIgnoreCase("lesson", pageable)).thenReturn(page);

        var response = lessonService.findByTitleContainingIgnoreCase("lesson", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals("Lesson 1", response.getContent().get(0).title());
        assertEquals(1, response.getContent().get(0).orderIndex());
        assertEquals(course.getId(), response.getContent().get(0).courseId());

        verify(lessonRepository).findByTitleContainingIgnoreCase("lesson", pageable);
    }

    @Test
    void shouldGetLessonById() {
        var id = UUID.randomUUID();

        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var lesson = Lesson.builder().id(UUID.randomUUID()).title("Lesson 1").orderIndex(1).course(course).build();
        
        when(lessonRepository.findById(id)).thenReturn(Optional.of(lesson));

        var response = lessonService.getLessonById(id);

        assertNotNull(response);
        assertEquals(lesson.getId(), response.id());
        assertEquals(lesson.getTitle(), response.title());
        assertEquals(lesson.getOrderIndex(), response.orderIndex());
        assertEquals(course.getId(), response.courseId());

        verify(lessonRepository).findById(id);
    }
}
