package programacionWeb.taller1.services;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import programacionWeb.taller1.api.dto.InstructorProfileDtos.*;

public interface InstructorProfileService {
    InstructorProfileResponse createInstructorProfile(InstructorProfileCreateRequest request, UUID instructorId);
    InstructorProfileResponse getInstructorProfile(UUID id);
    void delete(UUID id);
    Page<InstructorProfileResponse> findByInstructorFullNameIgnoreCase(String fullName, Pageable pageable);
    Optional<InstructorProfileResponse> findByPhoneNumber(String email);
    boolean existsByPhoneNumber(String email);
}
