package programacionWeb.taller1.repositories;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.InstructorProfile;


public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, UUID> {
    Page<InstructorProfile> findByInstructor_FullNameIgnoreCase(String fullName, Pageable pageable);

    Optional<InstructorProfile> findByPhoneNumber(String phoneNumber);

    Boolean existsByPhoneNumber(String phoneNumber);
}