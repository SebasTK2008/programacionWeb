package programacionWeb.taller1.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, UUID> {

    List<Lesson> findByCourse_Title(String courseTitle);

    List<Lesson> findByTitleContainingIgnoreCase(String title);
    
}
