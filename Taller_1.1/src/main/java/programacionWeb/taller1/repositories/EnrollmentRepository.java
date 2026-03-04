package programacionWeb.taller1.repositories;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Enrollment;


public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    List<Enrollment> findByStudent_FullName(String fullName);
    List<Enrollment> findByCourse_Title(String title);

    List<Enrollment> findByStudent_Id(UUID studentId);

    List<Enrollment> findByCourse_Id(UUID courseId);

    List<Enrollment> findByStatus(String status);

    List<Enrollment> findByEnrolledAtBetween(Instant start, Instant end);

    List<Enrollment> findByEnrolledAtAfter(Instant date);

    // ¿Está un estudiante inscrito en un curso específico?
    Optional<Enrollment> findByStudent_IdAndCourse_Id(UUID studentId, UUID courseId);

// Inscripciones de un estudiante con cierto estado
    List<Enrollment> findByStudent_IdAndStatus(UUID studentId, String status);
}
