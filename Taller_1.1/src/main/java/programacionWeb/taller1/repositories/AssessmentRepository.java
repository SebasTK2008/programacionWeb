package programacionWeb.taller1.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Assessment;

public interface AssessmentRepository extends JpaRepository<Assessment,UUID> {

    Optional<Assessment> findByStudent_FullName(String fullName);

    List<Assessment> findByCourse_Id(UUID courseId);

    List<Assessment> findByType(String type);

    List<Assessment> findByStudent_IdAndScoreGreaterThanEqual(UUID studentId, int score);

    List<Assessment> findByStudent_IdAndType(UUID studentId, String type);
}