package programacionWeb.taller1.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import programacionWeb.taller1.entities.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {
    Page<Lesson> findByCourse_TitleIgnoreCase(String courseTitle, Pageable pageable);

    Page<Lesson> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Retorna todas las clases de un curso ordenadas por su índice de orden
    @Query("SELECT l FROM Lesson l WHERE l.course.title = :courseTitle ORDER BY l.orderIndex DESC")
    Page<Lesson> findAllLessonsOrderByOrderIndex(@Param("courseTitle") String courseTitle, Pageable pageable);
}
