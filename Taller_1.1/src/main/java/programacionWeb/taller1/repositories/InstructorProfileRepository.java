package programacionWeb.taller1.repositories;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import programacionWeb.taller1.entities.InstructorProfile;


public interface InstructorProfileRepository extends JpaRepository<InstructorProfile, UUID> {
    List<InstructorProfile> findByInstructor_FullName(String fullName);
    List<InstructorProfile> findByInstructor_Email(String email);

    List<InstructorProfile> findByPhoneNumber(String phoneNumber);
}