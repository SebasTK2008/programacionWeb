package programacionWeb.taller1.services;

import java.util.UUID;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import programacionWeb.taller1.api.dto.InstructorProfileDtos.InstructorProfileCreateRequest;
import programacionWeb.taller1.api.dto.InstructorProfileDtos.InstructorProfileResponse;
import programacionWeb.taller1.repositories.InstructorProfileRepository;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.services.mapper.InstructorProfileMapper;
import programacionWeb.taller1.api.dto.InstructorProfileDtos.*;
import programacionWeb.taller1.entities.InstructorProfile;

@Service
@RequiredArgsConstructor
public class InstructorProfileServiceImpl implements InstructorProfileService {
    
    private final InstructorRepository instructorRepository;
    private final InstructorProfileRepository instructorProfileRepository;
    private final InstructorProfileMapper instructorProfileMapper;

    @Override
    @Transactional
    public InstructorProfileResponse createInstructorProfile(InstructorProfileCreateRequest request, UUID instructorId) {
        InstructorProfile profile = instructorProfileMapper.toEntity(request);
        var instructor = instructorRepository.findById(instructorId).orElseThrow(() -> new IllegalArgumentException("Instructor no encontrado"));
        
        profile.setInstructor(instructor);

        InstructorProfile saved = instructorProfileRepository.save(profile);
        return instructorProfileMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public InstructorProfileResponse getInstructorProfile(UUID id) {
        InstructorProfile profile = instructorProfileRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Perfil de instructor no encontrado"));
        return instructorProfileMapper.toResponse(profile);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        InstructorProfile profile = instructorProfileRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Perfil de instructor no encontrado"));
        instructorProfileRepository.delete(profile);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<InstructorProfileResponse> findByInstructorFullNameIgnoreCase(String fullName, Pageable pageable) {
        return instructorProfileRepository.findByInstructor_FullNameIgnoreCase(fullName, pageable)
                .map(instructorProfileMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InstructorProfileResponse> findByPhoneNumber(String number) {
        return instructorProfileRepository.findByPhoneNumber(number).map(instructorProfileMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByPhoneNumber(String number) {
        return instructorProfileRepository.existsByPhoneNumber(number);
    }
}
