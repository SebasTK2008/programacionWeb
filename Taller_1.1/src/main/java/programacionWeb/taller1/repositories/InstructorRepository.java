package programacionWeb.taller1.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, UUID> {
    List<Instructor> findByFullNameContainingIgnoreCase(String fullName);
    List<Instructor> findByEmail(String email);
}
