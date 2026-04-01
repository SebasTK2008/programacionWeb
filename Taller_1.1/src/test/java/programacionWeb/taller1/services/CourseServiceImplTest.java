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

import java.util.UUID;
import java.time.Instant;
import java.util.Optional;
import java.util.List;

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

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        when(courseRepository.findById(id)).thenReturn(Optional.of(course));

        courseService.delete(id);

        verify(courseRepository).findById(id);
        verify(courseRepository).delete(course);
    }

    @Test
    void shouldFindActiveCoursesByStatus() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findActiveCoursesByStatus("Open", pageable)).thenReturn(page);

        var response = courseService.findActiveCoursesByStatus("Open", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findActiveCoursesByStatus("Open", pageable);
    }

    @Test
    void shouldFindByActiveTrue() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByActiveTrue(pageable)).thenReturn(page);

        var response = courseService.findByActiveTrue(pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByActiveTrue(pageable);
    }

    @Test
    void shouldFindByInstructorFullName() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByInstructor_FullName("John Doe", pageable)).thenReturn(page);

        var response = courseService.findByInstructorFullName("John Doe", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByInstructor_FullName("John Doe", pageable);
    }

    @Test
    void shouldFindByInstructorId() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByInstructor_Id(instructor.getId(), pageable)).thenReturn(page);

        var response = courseService.findByInstructorId(instructor.getId(), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByInstructor_Id(instructor.getId(), pageable);
    }

    @Test
    void shouldFindByInstructorIdAndStatus() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByInstructor_IdAndStatus(instructor.getId(), "Open", pageable)).thenReturn(page);

        var response = courseService.findByInstructorIdAndStatus(instructor.getId(), "Open", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByInstructor_IdAndStatus(instructor.getId(), "Open", pageable);
    }

    @Test
    void shouldFindByStatus() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByStatus("Open", pageable)).thenReturn(page);

        var response = courseService.findByStatus("Open", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByStatus("Open", pageable);
    }

    @Test
    void shouldFindByTitleContainingIgnoreCase() {
        var id = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        var page = new PageImpl<>(List.of(course), pageable, 1);

        when(courseRepository.findByTitleContainingIgnoreCase("title", pageable)).thenReturn(page);

        var response = courseService.findByTitleContainingIgnoreCase("title", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(id, response.getContent().get(0).id());
        assertEquals("Course Title", response.getContent().get(0).title());
        assertEquals("Open", response.getContent().get(0).status());
        assertEquals(true, response.getContent().get(0).active());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(courseRepository).findByTitleContainingIgnoreCase("title", pageable);
    }

    @Test
    void shouldGetCourse() {
        var id = UUID.randomUUID();

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        when(courseRepository.findById(id)).thenReturn(Optional.of(course));

        var response = courseService.getCourse(id);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals("Course Title", response.title());
        assertEquals("Open", response.status());
        assertEquals(true, response.active());
        assertEquals(instructor.getId(), response.instructorId());

        verify(courseRepository).findById(id);
    }

    @Test
    void shouldUpdateCourse() {
        var id = UUID.randomUUID();
        var instructorId = UUID.randomUUID();

        var request = new CourseCreateRequest("Updated Course Title", "Closed", false);
        var instructor = Instructor.builder().id(instructorId).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(id).title("Course Title").status("Open").active(true).instructor(instructor).createdAt(Instant.now()).build();

        when(courseRepository.findById(id)).thenReturn(Optional.of(course));
        when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var response = courseService.updateCourse(id, request);

        assertNotNull(response);
        assertNotNull(response.updatedAt());
        assertEquals(id, response.id());
        assertEquals("Updated Course Title", response.title());
        assertEquals("Closed", response.status());
        assertEquals(false, response.active());
        assertEquals(instructor.getId(), response.instructorId());

        verify(courseRepository).findById(id);
        verify(courseRepository).save(any(Course.class));
    }
}
