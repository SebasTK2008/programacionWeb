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
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.UUID;
import java.time.Instant;
import java.util.Optional;

import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.services.mapper.CourseMapper;
import programacionWeb.taller1.api.dto.CourseDtos.*;
import programacionWeb.taller1.entities.Instructor;
import programacionWeb.taller1.entities.Course;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;
    @Mock
    private InstructorRepository instructorRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Spy
    private CourseMapper courseMapper = Mappers.getMapper(CourseMapper.class);

    @Test
    void shouldCreateCourseAndReturnResponseDto() {
        var courseId = UUID.randomUUID();
        var instructorId = UUID.randomUUID();

        var request = new CourseCreateRequest("Course Title", "Open", true);
        var instructor = Instructor.builder().id(instructorId).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();

        when(courseRepository.save(any())).thenAnswer(invocation -> {
            Course c = invocation.getArgument(0);
            c.setId(courseId);
            return c;
        });
        when(instructorRepository.findById(instructorId)).thenReturn(Optional.of(instructor));

        var response = courseService.createCourse(request, instructorId);

        assertNotNull(response);
        assertEquals(courseId, response.id());
        assertEquals(request.title(), response.title());
        assertEquals(request.status(), response.status());
        assertEquals(request.active(), response.active());
        assertEquals(instructorId, response.instructorId());

        verify(instructorRepository).findById(instructorId);
        verify(courseRepository).save((any(Course.class)));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();
        courseService.delete(id);

        verify(courseRepository).deleteById(id);
    }

    @Test
    void shouldFindActiveCoursesByStatus() {
        
    }

    @Test
    void shouldFindByActiveTrue() {

    }

    @Test
    void shouldFindByInstructorFullName() {

    }

    @Test
    void shouldFindByInstructorId() {

    }

    @Test
    void shouldFindByInstructorIdAndStatus() {

    }

    @Test
    void shouldFindByStatus() {

    }

    @Test
    void shouldFindByTitleContainingIgnoreCase() {

    }

    @Test
    void shouldGetCourse() {

    }

    @Test
    void shouldUpdateCourse() {

    }
}
