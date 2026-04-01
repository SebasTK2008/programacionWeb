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

import programacionWeb.taller1.api.dto.EnrollmentDtos.*;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Enrollment;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.EnrollmentRepository;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.services.mapper.EnrollmentMapper;

@ExtendWith(MockitoExtension.class)
public class EnrollmentServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    @Spy
    private EnrollmentMapper enrollmentMapper = Mappers.getMapper(EnrollmentMapper.class);

    @Test
    void shouldCreateEnrollmentAndReturnResponseDto() {
        var enrollmentId = UUID.randomUUID();
        var studentId = UUID.randomUUID();
        var courseId = UUID.randomUUID();

        var request = new EnrollmentCreateRequest("Pending", null);
        var student = Student.builder().id(studentId).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();

        when(enrollmentRepository.save(any())).thenAnswer(invocation -> {
            Enrollment e = invocation.getArgument(0);
            e.setId(enrollmentId);
            return e;
        });
        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        var response = enrollmentService.createEnrollment(request, studentId, courseId);

        assertNotNull(response);
        assertEquals(enrollmentId, response.id());
        assertEquals("Pending", response.status());
        assertEquals(studentId, response.studentId());
        assertEquals(courseId, response.courseId());
        assertEquals(null, response.enrolledAt());

        verify(studentRepository).findById(studentId);
        verify(courseRepository).findById(courseId);
        verify(enrollmentRepository).save(any(Enrollment.class));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(id).status("Pending").enrolledAt(null).student(student).course(course).build();

        when(enrollmentRepository.findById(id)).thenReturn(Optional.of(enrollment));

        enrollmentService.delete(id);

        verify(enrollmentRepository).findById(id);
        verify(enrollmentRepository).delete(enrollment);
    }

    @Test
    void shouldFindByCourseId() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Pending").enrolledAt(null).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByCourse_Id(courseId, pageable)).thenReturn(page);

        var response = enrollmentService.findByCourseId(courseId, pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Pending", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(null, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByCourse_Id(courseId, pageable);
    }

    @Test
    void shouldFindByCourseTitle() {
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Pending").enrolledAt(null).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByCourse_Title(course.getTitle(), pageable)).thenReturn(page);

        var response = enrollmentService.findByCourseTitle(course.getTitle(), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Pending", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(null, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByCourse_Title(course.getTitle(), pageable);
    }

    @Test
    void shouldFindByEnrolledAtAfter() {
        var instantNow = Instant.now();
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Confirmed").enrolledAt(instantNow).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByEnrolledAtAfter(instantNow.minusSeconds(200), pageable)).thenReturn(page);

        var response = enrollmentService.findByEnrolledAtAfter(instantNow.minusSeconds(200), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Confirmed", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(instantNow, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByEnrolledAtAfter(instantNow.minusSeconds(200), pageable);
    }

    @Test
    void shouldFindByEnrolledAtBetween() {
        var instantNow = Instant.now();
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Confirmed").enrolledAt(instantNow).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByEnrolledAtBetween(instantNow.minusSeconds(200), instantNow.plusSeconds(200), pageable)).thenReturn(page);

        var response = enrollmentService.findByEnrolledAtBetween(instantNow.minusSeconds(200), instantNow.plusSeconds(200), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Confirmed", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(instantNow, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByEnrolledAtBetween(instantNow.minusSeconds(200), instantNow.plusSeconds(200), pageable);
    }

    @Test
    void shouldFindByStatus() {
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Pending").enrolledAt(null).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByStatus(enrollment.getStatus(), pageable)).thenReturn(page);

        var response = enrollmentService.findByStatus(enrollment.getStatus(), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Pending", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(null, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByStatus(enrollment.getStatus(), pageable);
    }

    @Test
    void shouldFindByStudentFullName() {
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Pending").enrolledAt(null).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByStudent_FullName(student.getFullName(), pageable)).thenReturn(page);

        var response = enrollmentService.findByStudentFullName(student.getFullName(), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Pending", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(null, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByStudent_FullName(student.getFullName(), pageable);
    }

    @Test
    void shouldFindByStudentId() {
        var pageable = PageRequest.of(0, 10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(UUID.randomUUID()).status("Pending").enrolledAt(null).student(student).course(course).build();
        
        var page = new PageImpl<>(List.of(enrollment), pageable, 1);

        when(enrollmentRepository.findByStudent_Id(student.getId(), pageable)).thenReturn(page);

        var response = enrollmentService.findByStudentId(student.getId(), pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(enrollment.getId(), response.getContent().get(0).id());
        assertEquals("Pending", response.getContent().get(0).status());
        assertEquals(student.getId(), response.getContent().get(0).studentId());
        assertEquals(course.getId(), response.getContent().get(0).courseId());
        assertEquals(null, response.getContent().get(0).enrolledAt());

        verify(enrollmentRepository).findByStudent_Id(student.getId(), pageable);
    }

    @Test
    void shouldGetEnrollmentById() {
        var id = UUID.randomUUID();

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var enrollment = Enrollment.builder().id(id).status("Pending").enrolledAt(null).student(student).course(course).build();
    
        when(enrollmentRepository.findById(id)).thenReturn(Optional.of(enrollment));

        var response = enrollmentService.getEnrollmentById(id);

        assertNotNull(response);
        assertEquals(enrollment.getId(), response.id());
        assertEquals("Pending", response.status());
        assertEquals(student.getId(), response.studentId());
        assertEquals(course.getId(), response.courseId());
        assertEquals(null, response.enrolledAt());

        verify(enrollmentRepository).findById(id);
    }

    @Test
    void shouldCountEnrollmentsByCourse() {
        var pageable = PageRequest.of(0, 10);

        var stats = new CourseEnrollmentStatsResponse(UUID.randomUUID(), "Math 1", 5L);
        var page = new PageImpl<>(List.of(stats), pageable, 1);

        when(enrollmentRepository.countEnrollmentsByCourse(pageable)).thenReturn(page);

        var response = enrollmentService.countEnrollmentsByCourse(pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(stats.courseId(), response.getContent().get(0).courseId());
        assertEquals(stats.courseTitle(), response.getContent().get(0).courseTitle());
        assertEquals(stats.enrollmentCount(), response.getContent().get(0).enrollmentCount());

        verify(enrollmentRepository).countEnrollmentsByCourse(pageable);
    }
}
