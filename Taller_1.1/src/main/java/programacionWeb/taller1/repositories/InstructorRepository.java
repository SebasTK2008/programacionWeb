package programacionWeb.taller1.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, UUID> {
    Page<Instructor> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    
    Optional<Instructor> findByEmail(String email);

    Boolean existsByEmail(String email);
}
