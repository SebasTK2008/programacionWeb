package programacionWeb.taller1.repositories;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Student;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    Page<Student> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    
    Optional<Student> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
