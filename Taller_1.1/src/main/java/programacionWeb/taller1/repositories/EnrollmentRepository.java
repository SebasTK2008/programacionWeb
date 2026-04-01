package programacionWeb.taller1.repositories;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import programacionWeb.taller1.api.dto.EnrollmentDtos.CourseEnrollmentStatsResponse;
import programacionWeb.taller1.entities.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    Page<Enrollment> findByStudent_FullName(String fullName, Pageable pageable);

    Page<Enrollment> findByCourse_Title(String title, Pageable pageable);

    Page<Enrollment> findByStudent_Id(UUID studentId, Pageable pageable);

    Page<Enrollment> findByCourse_Id(UUID courseId, Pageable pageable);

    Page<Enrollment> findByStatus(String status, Pageable pageable);

    Page<Enrollment> findByEnrolledAtBetween(Instant start, Instant end, Pageable pageable);

    Page<Enrollment> findByEnrolledAtAfter(Instant date, Pageable pageable);

    // ¿Un estudiante tiene inscripciones en un curso especifico?
   Page<Enrollment> findByStudent_IdAndCourse_Id(UUID studentId, UUID courseId, Pageable pageable);

    // Inscripciones de un estudiante con cierto estado
    Page<Enrollment> findByStudent_IdAndStatus(UUID studentId, String status, Pageable pageable);

    /* Metodo para obtener el conteo de estudiantes inscritos en cada curso,
    el metodo agrupa por id y titulo */
    @Query("SELECT new programacionWeb.taller1.api.dto.EnrollmentDtos$CourseEnrollmentStatsResponse(c.id, c.title, COUNT(DISTINCT e.student.id))" +
           " FROM Enrollment e JOIN e.course c" + 
           " GROUP BY c.id, c.title" +
           " ORDER BY COUNT(DISTINCT e.student.id) DESC")
    Page<CourseEnrollmentStatsResponse> countEnrollmentsByCourse(Pageable pageable);
}
