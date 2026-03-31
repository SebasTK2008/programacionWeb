package programacionWeb.taller1.services;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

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
    
    @Spy private AssessmentMapper assessmentMapper = Mappers.getMapper(AssessmentMapper.class);

    @Test
    void shouldCreateAndReturnResponseDto() {
        var studentId = UUID.randomUUID();
        var courseId = UUID.randomUUID();
        var assessmentId = UUID.randomUUID();

        var request = new AssessmentCreateRequest("Quiz", 90, Instant.now());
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

        verify(studentRepository).findById(studentId);
        verify(courseRepository).findById(courseId);
        verify(assessmentRepository).save(any(Assessment.class));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();
        assessmentService.delete(id);

        verify(assessmentRepository).deleteById(id);
    }

    @Test
    void shouldFindByCourseId() {

    }

    @Test
    void shouldFindByStudentFullName() {

    }

    @Test
    void shouldFindByStudentIdAndScoreGreaterThanEqual() {

    }

    @Test
    void shouldFindByStudentIdAndType() {

    }

    @Test
    void shouldFindByTakenAtBetween() {

    }

    @Test
    void shouldFindByType() {

    }

    @Test
    void shouldGetAssessment() {

    }
}
