package programacionWeb.taller1.services;

import java.util.UUID;
import java.time.Instant;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import programacionWeb.taller1.api.dto.AssessmentDtos.*;
import programacionWeb.taller1.repositories.AssessmentRepository;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.services.mapper.AssessmentMapper;
import programacionWeb.taller1.entities.Assessment;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.entities.Course;

@Service
@RequiredArgsConstructor

public class AssessmentServiceImpl implements AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final AssessmentMapper assessmentMapper;

    @Override
    @Transactional
    public AssessmentResponse createAssessment(AssessmentCreateRequest request, UUID studentId, UUID courseId) {
        Assessment assessment = assessmentMapper.toEntity(request);
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        assessment.setStudent(student);
        assessment.setCourse(course);

        Assessment saved = assessmentRepository.save(assessment);
        return assessmentMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AssessmentResponse getAssessment(UUID id) {
        Assessment assessment = assessmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Evaluación no encontrada"));
        return assessmentMapper.toResponse(assessment);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Assessment assessment = assessmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Evaluación no encontrada"));
        assessmentRepository.delete(assessment);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByStudentFullName(String fullname, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByStudent_FullName(fullname, pageable).map(assessmentMapper::toResponse); // Se puede usar una Lambda (m -> assessmentMapper.toResponse(m)) tambien
        return assessments;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByCourseId(UUID courseId, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByCourse_Id(courseId, pageable).map(assessmentMapper::toResponse);
        return assessments;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByType(String type, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByType(type, pageable).map(assessmentMapper::toResponse);
        return assessments;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByStudentIdAndScoreGreaterThanEqual(UUID studentId, int score, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByStudent_IdAndScoreGreaterThanEqual(studentId, score, pageable).map(assessmentMapper::toResponse);
        return assessments;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByStudentIdAndType(UUID studentId, String type, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByStudent_IdAndType(studentId, type, pageable).map(assessmentMapper::toResponse);
        return assessments;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssessmentResponse> findByTakenAtBetween(Instant startDate, Instant endDate, Pageable pageable) {
        Page<AssessmentResponse> assessments = assessmentRepository.findByTakenAtBetween(startDate, endDate, pageable).map(assessmentMapper::toResponse);
        return assessments;
    }
}
