package programacionWeb.taller1.repositories;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.Student;

public interface StudentRepository extends JpaRepository<Student, UUID> {
    List<Student> findByFullNameContainingIgnoreCase(String fullName);
    List<Student> findByEmail(String email);
    
    boolean existsByEmail(String email);
}
