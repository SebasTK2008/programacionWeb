package programacionWeb.taller1.repositories;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import programacionWeb.taller1.entities.Course;

public interface CourseRepository extends JpaRepository<Course, UUID> {
    Page<Course> findByActiveTrue(Pageable pageable);

    Page<Course> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    
    Page<Course> findByInstructor_FullName(String fullName, Pageable pageable);

    Page<Course> findByInstructor_Id(UUID instructorId, Pageable pageable);

    Page<Course> findByStatus(String status, Pageable pageable);

    Page<Course> findByInstructor_IdAndStatus(UUID instructorId, String status, Pageable pageable);

    // Buscar cursos activos por estado, utiliza un parametro String pero en un futuro seria mejor usar un Enum
    @Query("SELECT c FROM Course c WHERE c.status = :status AND c.active = true")
    Page<Course> findActiveCoursesByStatus(@Param("status") String status, Pageable pageable);
}
