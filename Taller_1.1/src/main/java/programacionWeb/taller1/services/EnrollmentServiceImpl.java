package programacionWeb.taller1.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.AllArgsConstructor;
import programacionWeb.taller1.api.dto.EnrollmentDtos.*;
import programacionWeb.taller1.entities.Enrollment;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.EnrollmentRepository;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.services.mapper.EnrollmentMapper;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.entities.Course;

@Service
@AllArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    
    @Override
    @Transactional
    public EnrollmentResponse createEnrollment(EnrollmentCreateRequest request, UUID studentId, UUID courseId) {
        Enrollment enrollment = enrollmentMapper.toEntity(request);
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        enrollment.setStudent(student);
        enrollment.setCourse(course);

        Enrollment saved = enrollmentRepository.save(enrollment);
        return enrollmentMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Enrollment enrollment = enrollmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Inscripción no encontrada"));
        enrollmentRepository.delete(enrollment);   
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByCourseId(UUID courseId, Pageable pageable) {
        
        return enrollmentRepository.findByCourse_Id(courseId, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByCourseTitle(String title, Pageable pageable) {
       
        return enrollmentRepository.findByCourse_Title(title, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByEnrolledAtAfter(Instant date, Pageable pageable) {
        
        return enrollmentRepository.findByEnrolledAtAfter(date, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByEnrolledAtBetween(Instant start, Instant end, Pageable pageable) {
        
        return enrollmentRepository.findByEnrolledAtBetween(start, end, pageable).map(enrollmentMapper::toResponse);
       
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByStatus(String status, Pageable pageable) {
        
        return enrollmentRepository.findByStatus(status, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByStudentFullName(String fullName, Pageable pageable) {
        
        return enrollmentRepository.findByStudent_FullName(fullName, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EnrollmentResponse> findByStudentId(UUID studentId, Pageable pageable) {
        
        return enrollmentRepository.findByStudent_Id(studentId, pageable).map(enrollmentMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public EnrollmentResponse getEnrollmentById(UUID id) {
        Enrollment enrollment = enrollmentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Inscripción no encontrada"));
        return enrollmentMapper.toResponse(enrollment);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseEnrollmentStatsResponse> countEnrollmentsByCourse(Pageable pageable) {
        return enrollmentRepository.countEnrollmentsByCourse(pageable);
    }
}
