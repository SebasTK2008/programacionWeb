package programacionWeb.taller1.services;

import java.util.UUID;
import java.time.Instant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import programacionWeb.taller1.api.dto.AssessmentDtos.*;

public class AssessmentServiceImpl implements AssessmentService {
    @Override
    public AssessmentResponse createAssessment(AssessmentCreateRequest request, UUID studentId, UUID courseId) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public AssessmentResponse getAssessment(UUID id) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void delete(UUID id) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public Page<AssessmentResponse> findByStudentFullName(String fullname, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Page<AssessmentResponse> findByCourseId(UUID courseId, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Page<AssessmentResponse> findByType(String type, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Page<AssessmentResponse> findByStudentIdAndScoreGreaterThanEqual(UUID studentId, int score, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Page<AssessmentResponse> findByStudentIdAndType(UUID studentId, String type, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Page<AssessmentResponse> findByTakenAtBetween(Instant startDate, Instant endDate, Pageable pageable) {
        // TODO Auto-generated method stub
        return null;
    }
}
