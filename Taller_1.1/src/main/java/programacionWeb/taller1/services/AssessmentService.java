package programacionWeb.taller1.services;

import java.util.UUID;
import java.time.Instant;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import programacionWeb.taller1.api.dto.AssessmentDtos.*;

public interface AssessmentService {
    AssessmentResponse createAssessment(AssessmentCreateRequest request, UUID studentId, UUID courseId);

    AssessmentResponse getAssessment(UUID id);

    void delete(UUID id);

    Page<AssessmentResponse> findByStudentFullName (String fullname, Pageable pageable);

    Page<AssessmentResponse> findByCourseId (UUID courseId, Pageable pageable);

    Page<AssessmentResponse> findByType (String type, Pageable pageable);

    Page<AssessmentResponse> findByStudentIdAndScoreGreaterThanEqual (UUID studentId, int score, Pageable pageable);

    Page<AssessmentResponse> findByStudentIdAndType (UUID studentId, String type, Pageable pageable);

    Page<AssessmentResponse> findByTakenAtBetween (Instant startDate, Instant endDate, Pageable pageable);
}
