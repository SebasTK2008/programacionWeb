package programacionWeb.taller1.services;

import java.util.UUID;
import java.util.Optional;
import java.time.Instant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import programacionWeb.taller1.api.dto.InstructorDtos.*;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.repositories.InstructorProfileRepository;
import programacionWeb.taller1.services.mapper.InstructorMapper;
import programacionWeb.taller1.entities.Instructor;

@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {

    private final InstructorRepository instructorRepository;
    private final InstructorProfileRepository instructorProfileRepository;
    private final InstructorMapper instructorMapper;

    @Override
    @Transactional
    public InstructorResponse createInstructor(InstructorCreateRequest request, UUID instructorProfileId) {
        Instructor instructor = instructorMapper.toEntity(request);
        var instructorProfile = instructorProfileRepository.findById(instructorProfileId)
                .orElseThrow(() -> new IllegalArgumentException("Perfil de instructor no encontrado para el ID proporcionado"));

        instructor.setProfile(instructorProfile);
        instructor.setCreatedAt(Instant.now());

        Instructor saved = instructorRepository.save(instructor);
        return instructorMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public InstructorResponse getInstructor(UUID id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Instructor no encontrado para el ID proporcionado"));

        return instructorMapper.toResponse(instructor);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Instructor no encontrado para el ID proporcionado"));

        instructorRepository.delete(instructor);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<InstructorResponse> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable) {
        return instructorRepository.findByFullNameContainingIgnoreCase(fullName, pageable)
                .map(instructorMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<InstructorResponse> findByEmail(String email) {
        return instructorRepository.findByEmail(email).map(instructorMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return instructorRepository.existsByEmail(email);
    } 
}
