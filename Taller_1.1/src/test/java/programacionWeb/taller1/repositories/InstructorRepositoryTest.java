package programacionWeb.taller1.repositories;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Instructor;

public class InstructorRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private InstructorRepository instructorRepository;

    @Test
    @DisplayName("Instructor: guarda correctamente")
    void shouldSave() {
        // Given
        var saved = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getFullName()).isEqualTo("John Doe");
        assertThat(saved.getEmail()).isEqualTo("john.doe@example.com");
    }

    @Test
    @DisplayName("Instructor: borra correctamente")
    void shouldDelete() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        instructorRepository.delete(instructor);

        // Then
        assertThat(instructorRepository.findById(instructor.getId())).isNotPresent();
    }

    @Test
    @DisplayName("Instructor: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        instructor.setFullName("Jane Doe");
        instructor.setEmail("jane.doe@example.com");

        // When
        var updated = instructorRepository.save(instructor);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(instructor.getId());
        assertThat(updated.getFullName()).isEqualTo("Jane Doe");
        assertThat(updated.getEmail()).isEqualTo("jane.doe@example.com");
    }

    @Test
    @DisplayName("Instructor: encuentra por ID")
    void shouldFindById() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = instructorRepository.findById(instructor.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(instructor.getId());
    }

    @Test
    @DisplayName("Instructor: encuentra todos los instructores")
    void shouldFindAll() {
        // Given
        var instructor1 = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var instructor2 = instructorRepository.save(Instructor.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = instructorRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Instructor::getId).containsExactlyInAnyOrder(instructor1.getId(), instructor2.getId());
    }

    @Test
    @DisplayName("Instructor: verifica existencia por email")
    void shouldExistsByEmail() {
        // Given
        instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var exists = instructorRepository.existsByEmail("john.doe@example.com");

        // Then
        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("Instructor: encuentra por email")
    void shouldFindByEmail() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = instructorRepository.findByEmail("john.doe@example.com");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(instructor.getId());
    }

    @Test
    @DisplayName("Instructor: encuentra por nombre completo (case-insensitive)")
    void shouldFindByFullNameContainingIgnoreCase() {
        // Given
        var instructor1 = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var instructor2 = instructorRepository.save(Instructor.builder().fullName("John Andres").email("john.andres@example.com").createdAt(Instant.now()).build());

        // When
        var found = instructorRepository.findByFullNameContainingIgnoreCase("john", Pageable.ofSize(2)).getContent();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Instructor::getId).containsExactlyInAnyOrder(instructor1.getId(), instructor2.getId());
    }
}
