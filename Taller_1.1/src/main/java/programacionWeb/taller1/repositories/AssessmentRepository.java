package programacionWeb.taller1.repositories;

import java.util.UUID;
import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Assessment;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AssessmentRepository extends JpaRepository<Assessment,UUID> {
    Page<Assessment> findByStudent_FullName(String fullName, Pageable pageable);
    
    Page<Assessment> findByCourse_Id(UUID courseId, Pageable pageable);

    Page<Assessment> findByType(String type, Pageable pageable);

    Page<Assessment> findByStudent_IdAndScoreGreaterThanEqual(UUID studentId, int score, Pageable pageable);

    Page<Assessment> findByStudent_IdAndType(UUID studentId, String type, Pageable pageable);

    Page<Assessment> findByTakenAtBetween(Instant startDate, Instant endDate, Pageable pageable);
}