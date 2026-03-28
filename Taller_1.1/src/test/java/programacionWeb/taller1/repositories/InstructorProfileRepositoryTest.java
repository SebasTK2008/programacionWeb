package programacionWeb.taller1.repositories;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Instructor;
import programacionWeb.taller1.entities.InstructorProfile;

public class InstructorProfileRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private InstructorProfileRepository instructorProfileRepository;
    @Autowired
    private InstructorRepository instructorRepository;

    @Test
    @DisplayName("InstructorProfile: guarda correctamente")
    void shouldSave() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var saved = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getPhoneNumber()).isEqualTo("123456789");
        assertThat(saved.getInstructor()).isNotNull();
        assertThat(saved.getInstructor().getId()).isEqualTo(instructor.getId());
    }

    @Test
    @DisplayName("InstructorProfile: borra correctamente")
    void shouldDelete() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var profile = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When
        instructorProfileRepository.delete(profile);

        // Then
        assertThat(instructorProfileRepository.findById(profile.getId())).isNotPresent();
        assertThat(instructorRepository.findById(instructor.getId())).isPresent();
    }

    @Test
    @DisplayName("InstructorProfile: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var profile = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());
        profile.setPhoneNumber("987654321");

        // When
        var updated = instructorProfileRepository.save(profile);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(profile.getId());
        assertThat(updated.getPhoneNumber()).isEqualTo("987654321");
    }

    @Test
    @DisplayName("InstructorProfile: encuentra por ID")
    void shouldFindById() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var profile = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When
        var found = instructorProfileRepository.findById(profile.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(profile.getId());
    }

    @Test
    @DisplayName("InstructorProfile: encuentra todos los perfiles de instructores")
    void shouldFindAll() {
        // Given
        var instructor1 = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var instructor2 = instructorRepository.save(Instructor.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        var profile1 = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor1).build());
        var profile2 = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("987654321").instructor(instructor2).build());

        // When
        var found = instructorProfileRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(InstructorProfile::getId).containsExactlyInAnyOrder(profile1.getId(), profile2.getId());
    }

    @Test
    @DisplayName("InstructorProfile: verifica existencia por número de teléfono")
    void shouldExistsByPhoneNumber() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When
        var exists = instructorProfileRepository.existsByPhoneNumber("123456789");

        // Then
        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("InstructorProfile: encuentra por nombre completo del instructor (case-insensitive)")
    void shouldFindByInstructor_FullName() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var profile = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When
        var found = (instructorProfileRepository.findByInstructor_FullNameIgnoreCase("john doe", Pageable.ofSize(1))).getContent();

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(InstructorProfile::getId).containsExactly(profile.getId());
    }

    @Test
    @DisplayName("InstructorProfile: encuentra por número de teléfono")
    void shouldFindByPhoneNumber() {
        // Given
        var instructor = instructorRepository.save(Instructor.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var profile = instructorProfileRepository.save(InstructorProfile.builder().phoneNumber("123456789").instructor(instructor).build());

        // When
        var found = instructorProfileRepository.findByPhoneNumber("123456789");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(profile.getId());
    }
}
