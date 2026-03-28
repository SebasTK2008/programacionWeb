package programacionWeb.taller1.repositories;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Lesson;

public class LessonRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private LessonRepository lessonRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("Lesson: guarda correctamente")
    void shouldSave() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var saved = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Introduction to Java");
    }

    @Test
    @DisplayName("Lesson: borra correctamente")
    void shouldDelete() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());

        // When
        lessonRepository.delete(lesson);
        
        // Then
        assertThat(lessonRepository.findById(lesson.getId())).isNotPresent();
    }

    @Test
    @DisplayName("Lesson: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());
        lesson.setTitle("Advanced Java Programming");
        lesson.setOrderIndex(2);

        // When
        var updated = lessonRepository.save(lesson);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(lesson.getId());
        assertThat(updated.getTitle()).isEqualTo("Advanced Java Programming");
        assertThat(updated.getOrderIndex()).isEqualTo(2);
    }

    @Test
    @DisplayName("Lesson: encuentra por ID")
    void shouldFindById() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());

        // When
        var found = lessonRepository.findById(lesson.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(lesson.getId());
    }

    @Test
    @DisplayName("Lesson: encuentra todos los lessons")
    void shouldFindAll() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson1 = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());
        var lesson2 = lessonRepository.save(Lesson.builder().title("Advanced Java Programming").orderIndex(2).course(course).build());

        // When
        var found = lessonRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Lesson::getId).containsExactlyInAnyOrder(lesson1.getId(), lesson2.getId());
    }

    @Test
    @DisplayName("Lesson: encuentra todas las lecciones de un curso ordenadas por índice de orden")
    void shouldFindAllLessonsOrderByOrderIndex() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());

        var Lesson1 = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(2).course(course).build());
        var Lesson2 = lessonRepository.save(Lesson.builder().title("Advanced Java Programming").orderIndex(1).course(course).build());
        var Lesson3 = lessonRepository.save(Lesson.builder().title("OOP Concepts").orderIndex(4).course(course).build());
        var Lesson4 = lessonRepository.save(Lesson.builder().title("Data Structures").orderIndex(3).course(course).build());

        // When
        var found = (lessonRepository.findAllLessonsByCourseOrderByOrderIndex(course.getId(), Pageable.ofSize(4))).getContent();

        // Then
        assertThat(found).hasSize(4);
        assertThat(found).extracting(Lesson::getId).containsExactly(Lesson2.getId(), Lesson1.getId(), Lesson4.getId(), Lesson3.getId());
    }

    @Test
    @DisplayName("Lesson: encuentra por título (ignorando mayúsculas/minúsculas)")
    void shouldFindByCourse_TitleIgnoreCase() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());

        // When
        var found = (lessonRepository.findByCourse_TitleIgnoreCase("java course", Pageable.ofSize(1))).getContent();

        // Then
        assertThat(found).hasSize(1);
        assertThat(found.get(0).getId()).isEqualTo(lesson.getId());
    }

    @Test
    @DisplayName("Lesson: encuentra por título conteniendo (ignorando mayúsculas/minúsculas)")
    void shouldFindByTitleContainingIgnoreCase() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Closed").build());
        var lesson = lessonRepository.save(Lesson.builder().title("Introduction to Java").orderIndex(1).course(course).build());

        // When
        var found = (lessonRepository.findByTitleContainingIgnoreCase("java", Pageable.ofSize(1))).getContent();

        // Then
        assertThat(found).hasSize(1);
        assertThat(found.get(0).getId()).isEqualTo(lesson.getId());
    }
}
