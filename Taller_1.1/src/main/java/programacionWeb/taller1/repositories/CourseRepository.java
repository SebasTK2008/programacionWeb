package programacionWeb.taller1.repositories;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Course;

public interface CourseRepository extends JpaRepository<Course, UUID> {
    List<Course> findByTitleContainingIgnoreCase(String title);
    List<Course> findByInstructor_FullName(String fullName);

    List<Course> findByStatus(String status);
    
    List<Course> findByInstructor_IdAndStatus(UUID instructorId, String status);
}
