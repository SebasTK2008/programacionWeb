package programacionWeb.taller1.services;

import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.Instant;
import programacionWeb.taller1.api.dto.EnrollmentDtos.*;

public interface EnrollmentService{
    EnrollmentResponse createEnrollment(EnrollmentCreateRequest request, UUID studentId, UUID courseId);
    EnrollmentResponse getEnrollmentById(UUID id);
    void delete(UUID id);
    Page<EnrollmentResponse> findByEnrolledAtAfter(Instant date, Pageable pageable);
    Page<EnrollmentResponse> findByStudentId(UUID studentId, Pageable pageable);
    Page<EnrollmentResponse> findByCourseId(UUID courseId, Pageable pageable);
    Page<EnrollmentResponse> findByStatus(String status, Pageable pageable);
    Page<EnrollmentResponse> findByStudentFullName(String fullName, Pageable pageable);
    Page<EnrollmentResponse> findByCourseTitle(String title, Pageable pageable);
    Page<EnrollmentResponse> findByEnrolledAtBetween(Instant start, Instant end, Pageable pageable);
    Page<CourseEnrollmentStatsResponse> countEnrollmentsByCourse(Pageable pageable);
}
