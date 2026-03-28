package programacionWeb.taller1.repositories;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Student;

public class StudentRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    @DisplayName("Student: guarda correctamente")
    void shouldSave() {
        // Given
        var saved = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("john.doe@example.com");
        assertThat(saved.getFullName()).isEqualTo("John Doe");
    }

    @Test
    @DisplayName("Student: borra correctamente")
    void shouldDelete() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        
        // When
        studentRepository.delete(student);
        
        // Then
        assertThat(studentRepository.findById(student.getId())).isNotPresent();
    }

    @Test
    @DisplayName("Student: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        student.setFullName("Jane Smith");
        student.setEmail("jane.smith@example.com");

        // When
        var updated = studentRepository.save(student);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(student.getId());
        assertThat(updated.getFullName()).isEqualTo("Jane Smith");
        assertThat(updated.getEmail()).isEqualTo("jane.smith@example.com");
    }

    @Test
    @DisplayName("Student: encuentra por ID")
    void shouldFindById() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = studentRepository.findById(student.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(student.getId());
    }

    @Test
    @DisplayName("Student: encuentra todos los estudiantes")
    void shouldFindAll() {
        // Given
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Smith").email("jane.smith@example.com").createdAt(Instant.now()).build());

        // When
        var found = studentRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Student::getId).containsExactlyInAnyOrder(student1.getId(), student2.getId());
    }

    @Test
    @DisplayName("Student: encuentra por email")
    void shouldFindByEmail() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = studentRepository.findByEmail("john.doe@example.com");

        // Then
        assertThat(found.get().getId()).isEqualTo(student.getId());
    }

    @Test
    @DisplayName("Student: verifica existencia por email")
    void shouldExistsByEmail() {
        // Given
        studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var exists = studentRepository.existsByEmail("john.doe@example.com");

        // Then
        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("Student: encuentra por nombre completo conteniendo (ignorando mayúsculas/minúsculas)")
    void shouldFindByFullNameContainingIgnoreCase() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());

        // When
        var found = (studentRepository.findByFullNameContainingIgnoreCase("john", Pageable.ofSize(10))).getContent();

        // Then
        assertThat(found).extracting(Student::getId).containsExactly(student.getId());
    }

    @Test
    @DisplayName("Student: encuentra varios por nombre completo conteniendo (ignorando mayúsculas/minúsculas)")
    void shouldFindAllByFullNameContainingIgnoreCase() {
        // Given
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("John Jose").email("john.jose@example.com").createdAt(Instant.now()).build());

        // When
        var found = (studentRepository.findByFullNameContainingIgnoreCase("john", Pageable.ofSize(10))).getContent();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Student::getId).containsExactlyInAnyOrder(student1.getId(), student2.getId());
    }
}
