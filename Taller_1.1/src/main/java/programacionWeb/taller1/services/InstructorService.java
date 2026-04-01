package programacionWeb.taller1.services;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import programacionWeb.taller1.api.dto.InstructorDtos.*;

public interface InstructorService {
    InstructorResponse createInstructor(InstructorCreateRequest request, UUID instructorProfileId);
    InstructorResponse getInstructor(UUID id);
    void delete(UUID id);
    Page<InstructorResponse> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Optional<InstructorResponse> findByEmail(String email);
    boolean existsByEmail(String email);
}
