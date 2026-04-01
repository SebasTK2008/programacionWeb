package programacionWeb.taller1.services;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import programacionWeb.taller1.api.dto.AssessmentDtos.AssessmentCreateRequest;
import programacionWeb.taller1.entities.Assessment;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.repositories.AssessmentRepository;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.services.mapper.AssessmentMapper;

@ExtendWith(MockitoExtension.class)
class AssessmentServiceImplTest {

    @Mock
    private AssessmentRepository assessmentRepository;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private CourseRepository courseRepository;
    
    @InjectMocks
    private AssessmentServiceImpl assessmentService;
    
    @Spy
    private AssessmentMapper assessmentMapper = Mappers.getMapper(AssessmentMapper.class);

    @Test
    void shouldCreateAndReturnResponseDto() {
        var studentId = UUID.randomUUID();
        var courseId = UUID.randomUUID();
        var assessmentId = UUID.randomUUID();
        var takenAt = Instant.now();

        var request = new AssessmentCreateRequest("Quiz", 90, takenAt);
        var student = Student.builder().id(studentId).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();


        when(assessmentRepository.save(any())).thenAnswer(invocation -> {
            Assessment a = invocation.getArgument(0);
            a.setId(assessmentId);
            return a;
        });
        when(studentRepository.findById(studentId)).thenReturn(Optional.of(student));
        when(courseRepository.findById(courseId)).thenReturn(Optional.of(course));

        var response = assessmentService.createAssessment(request, studentId, courseId);

        assertNotNull(response);
        assertEquals(assessmentId, response.id());
        assertEquals("Quiz", response.type());
        assertEquals(90, response.score());
        assertEquals(studentId, response.studentId());
        assertEquals(courseId, response.courseId());
        assertEquals(takenAt, response.takenAt());

        verify(studentRepository).findById(studentId);
        verify(courseRepository).findById(courseId);
        verify(assessmentRepository).save(any(Assessment.class));
    }

    @Test
    void shouldDelete() {
        var Id = UUID.randomUUID();

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(UUID.randomUUID()).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment = Assessment.builder().id(Id).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();

        when(assessmentRepository.findById(Id)).thenReturn(Optional.of(assessment));

        assessmentService.delete(Id);

        verify(assessmentRepository).findById(Id);
        verify(assessmentRepository).delete(assessment);
    }

    @Test
    void shouldFindByCourseId() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment = Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();

        var page= new PageImpl<>(List.of(assessment), pageable, 1);

        when(assessmentRepository.findByCourse_Id(courseId, pageable)).thenReturn(page);

        var response = assessmentService.findByCourseId(courseId,pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByCourse_Id(courseId, pageable);
    }

    @Test
    void shouldFindByStudentFullName() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        var page= new PageImpl<>(List.of(assessment), pageable, 1);

        when(assessmentRepository.findByStudent_FullName("John Doe", pageable)).thenReturn(page);

        var response = assessmentService.findByStudentFullName(student.getFullName(), pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByStudent_FullName(student.getFullName(), pageable);
    }

    @Test
    void shouldFindByStudentIdAndScoreGreaterThanEqual() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        var page= new PageImpl<>(List.of(assessment), pageable, 1);

        when(assessmentRepository.findByStudent_IdAndScoreGreaterThanEqual(student.getId(), assessment.getScore(), pageable)).thenReturn(page);

        var response= assessmentService.findByStudentIdAndScoreGreaterThanEqual(student.getId(), assessment.getScore(), pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByStudent_IdAndScoreGreaterThanEqual(student.getId(), assessment.getScore(), pageable);
    }

    @Test
    void shouldFindByStudentIdAndType() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        var page= new PageImpl<>(List.of(assessment), pageable, 1);
        
        when(assessmentRepository.findByStudent_IdAndType(student.getId(), assessment.getType(), pageable)).thenReturn(page);

        var response= assessmentService.findByStudentIdAndType(student.getId(), assessment.getType(), pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByStudent_IdAndType(student.getId(), assessment.getType(), pageable);
    }

    @Test
    void shouldFindByTakenAtBetween() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);
        var startDate = Instant.now().minusSeconds(3600);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        var page= new PageImpl<>(List.of(assessment), pageable, 1);
        
        when(assessmentRepository.findByTakenAtBetween(startDate, assessment.getTakenAt(), pageable)).thenReturn(page);

        var response= assessmentService.findByTakenAtBetween(startDate, assessment.getTakenAt(), pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByTakenAtBetween(startDate, assessment.getTakenAt(), pageable);
    }

    @Test
    void shouldFindByType() {
        var courseId = UUID.randomUUID();
        var pageable = PageRequest.of(0,10);

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        var page= new PageImpl<>(List.of(assessment), pageable, 1);
        
        when(assessmentRepository.findByType(assessment.getType(), pageable)).thenReturn(page);

        var response= assessmentService.findByType(assessment.getType(), pageable);

        assertNotNull(response);
        assertThat(response.getTotalElements()).isEqualTo(1);
        assertEquals(response.getContent().get(0).id(), assessment.getId());
        assertEquals(response.getContent().get(0).studentId(), student.getId());
        assertEquals(response.getContent().get(0).courseId(), course.getId());
        assertEquals(response.getContent().get(0).type(), assessment.getType());
        assertEquals(response.getContent().get(0).score(), assessment.getScore());
        assertEquals(response.getContent().get(0).takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findByType(assessment.getType(), pageable);
    }

    @Test
    void shouldGetAssessment() {
        var courseId = UUID.randomUUID();

        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var course = Course.builder().id(courseId).title("Math 1").status("Open").active(true).createdAt(Instant.now()).build();
        var assessment= Assessment.builder().id(UUID.randomUUID()).type("Quiz").score(90).takenAt(Instant.now()).course(course).student(student).build();
        
        when(assessmentRepository.findById(assessment.getId())).thenReturn(Optional.of(assessment));

        var response= assessmentService.getAssessment(assessment.getId());

        assertNotNull(response);
        assertEquals(response.id(), assessment.getId());
        assertEquals(response.studentId(), student.getId());
        assertEquals(response.courseId(), course.getId());
        assertEquals(response.type(), assessment.getType());
        assertEquals(response.score(), assessment.getScore());
        assertEquals(response.takenAt(), assessment.getTakenAt());

        verify(assessmentRepository).findById(assessment.getId());
    }
}
