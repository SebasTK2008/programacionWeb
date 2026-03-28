package programacionWeb.taller1.repositories;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Instructor;

public class CourseRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private InstructorRepository instructorRepository;

    @Test
    @DisplayName("Course: guarda correctamente")
    void shouldSave() {
        // Given
        var saved = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getTitle()).isEqualTo("Java Course");
        assertThat(saved.getStatus()).isEqualTo("Open");
    }

    @Test
    @DisplayName("Course: borra correctamente")
    void shouldDelete() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When
        courseRepository.delete(course);

        // Then
        assertThat(courseRepository.findById(course.getId())).isNotPresent();
    }

    @Test
    @DisplayName("Course: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        course.setTitle("Updated Java Course");
        course.setStatus("Closed");

        // When
        var updated = courseRepository.save(course);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(course.getId());
        assertThat(updated.getTitle()).isEqualTo("Updated Java Course");
        assertThat(updated.getStatus()).isEqualTo("Closed");
    }

    @Test
    @DisplayName("Course: encuentra por ID")
    void shouldFindById() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findById(course.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(course.getId());
    }

    @Test
    @DisplayName("Course: encuentra todos los cursos")
    void shouldFindAll() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var course2 = courseRepository.save(Course.builder().title("Python Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Course::getId).containsExactlyInAnyOrder(course1.getId(), course2.getId());
    }

    @Test
    @DisplayName("Course: encuentra los cursos activos segun su estado")
    void shouldFindActiveCoursesByStatus() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        courseRepository.save(Course.builder().title("Python Course").active(false).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findActiveCoursesByStatus("Open", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Course::getId).containsExactly(course1.getId());
        assertThat(found).extracting(Course::getTitle).containsExactly("Java Course");
    }

    @Test
    @DisplayName("Course: encuentra los cursos activos")
    void shouldFindByActiveTrue() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        courseRepository.save(Course.builder().title("Python Course").active(false).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findByActiveTrue(Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Course::getId).containsExactly(course1.getId());
        assertThat(found).extracting(Course::getTitle).containsExactly("Java Course");
    }

    @Test
    @DisplayName("Course: encuentra por el nombre completo del instructor")
    void shouldFindByInstructor_FullName() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").instructor(instructor).build());

        // When
        var found = courseRepository.findByInstructor_FullName("John Doe", Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Course::getId).containsExactly(course.getId());
        assertThat(found).extracting(Course::getInstructor).extracting(Instructor::getFullName).containsExactly("John Doe");
    }

    @Test
    @DisplayName("Course: encuentra por el ID del instructor y su estado")
    void shouldFindByInstructor_IdAndStatus() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").instructor(instructor).build());

        // When
        var found = courseRepository.findByInstructor_IdAndStatus(instructor.getId(), "Open", Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Course::getId).containsExactly(course.getId());
        assertThat(found).extracting(Course::getInstructor).extracting(Instructor::getFullName).containsExactly("John Doe");
    }

    @Test
    @DisplayName("Course: encuentra por el ID del instructor")
    void shouldFindByInstructor_id() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").instructor(instructor).build());

        // When
        var found = courseRepository.findByInstructor_id(instructor.getId(), Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Course::getId).containsExactly(course.getId());
        assertThat(found).extracting(Course::getInstructor).extracting(Instructor::getFullName).containsExactly("John Doe");
    }

    @Test
    @DisplayName("Course: encuentra por el estado")
    void shouldFindByStatus() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var course2 = courseRepository.save(Course.builder().title("Python Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findByStatus("Open", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Course::getId).containsExactlyInAnyOrder(course1.getId(), course2.getId());
    }

    @Test
    @DisplayName("Course: encuentra por el título conteniendo una palabra clave sin importar mayúsculas")
    void shouldFindByTitleContainingIgnoreCase() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var course2 = courseRepository.save(Course.builder().title("Advanced Java Course").active(true).createdAt(Instant.now()).status("Open").build());

        // When
        var found = courseRepository.findByTitleContainingIgnoreCase("java", Pageable.ofSize(2)).getContent();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Course::getId).containsExactlyInAnyOrder(course1.getId(), course2.getId());
    }
}
