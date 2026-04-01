package programacionWeb.taller1.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Spy;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageRequest;

import programacionWeb.taller1.repositories.InstructorProfileRepository;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.services.mapper.InstructorMapper;

import org.springframework.data.domain.PageImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Instant;
import java.util.UUID;
import java.util.Optional;
import java.util.List;

import programacionWeb.taller1.api.dto.InstructorDtos.*;
import programacionWeb.taller1.entities.Instructor;
import programacionWeb.taller1.entities.InstructorProfile;

@ExtendWith(MockitoExtension.class)
public class InstructorServiceImplTest {
    
    @Mock
    private InstructorRepository instructorRepository;
    @Mock
    private InstructorProfileRepository instructorProfileRepository;

    @InjectMocks
    private InstructorServiceImpl instructorService;

    @Spy
    private InstructorMapper instructorMapper = Mappers.getMapper(InstructorMapper.class);

    @Test
    void shouldCreateInstructor() {
        var instructorId = UUID.randomUUID();
        var instructorProfileId = UUID.randomUUID();

        var request = new InstructorCreateRequest("Johndoe@example.com", "John Doe");
        var instructorProfile = InstructorProfile.builder().id(instructorProfileId).phoneNumber("1234567890").bio("Bio example").build();
    
        when(instructorRepository.save(any())).thenAnswer(invocation -> {
            Instructor instructor = invocation.getArgument(0);
            instructor.setId(instructorId);
            return instructor;
        });
        when(instructorProfileRepository.findById(instructorProfileId)).thenReturn(Optional.of(instructorProfile));

        var response = instructorService.createInstructor(request, instructorProfileId);

        assertNotNull(response);
        assertEquals(instructorId, response.id());
        assertEquals(request.email(), response.email());
        assertEquals(request.fullName(), response.fullName());
        assertEquals(instructorProfileId, response.instructorProfileId());

        verify(instructorProfileRepository).findById(instructorProfileId);
        verify(instructorRepository).save(any(Instructor.class));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();

        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").build();
        var instructor = Instructor.builder().id(id).fullName("John Doe").email("johndoe@example.com").profile(instructorProfile).build();

        when(instructorRepository.findById(id)).thenReturn(Optional.of(instructor));

        instructorService.delete(id);

        verify(instructorRepository).findById(id);
        verify(instructorRepository).delete(any(Instructor.class));
    }

    @Test
    void shouldExistsByEmail() {
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").build();
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("johndoe@example.com").profile(instructorProfile).build();
       
        when(instructorRepository.existsByEmail(instructor.getEmail())).thenReturn(true);

        var response = instructorService.existsByEmail(instructor.getEmail());

        assertEquals(true, response);
        verify(instructorRepository).existsByEmail(instructor.getEmail());
    }

    @Test
    void shouldFindByEmail() {
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").build();
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("johndoe@example.com").profile(instructorProfile).build();

        when(instructorRepository.findByEmail(instructor.getEmail())).thenReturn(Optional.of(instructor));

        var response = instructorService.findByEmail(instructor.getEmail()).orElseThrow();

        assertEquals(instructor.getId(), response.id());
        assertEquals(instructor.getEmail(), response.email());
        assertEquals(instructor.getFullName(), response.fullName());
        assertEquals(instructorProfile.getId(), response.instructorProfileId());

        verify(instructorRepository).findByEmail(instructor.getEmail());
    }

    @Test
    void shouldFindByFullNameIgnoreCase() {
        var pageable = PageRequest.of(0, 10);

        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").build();
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("johndoe@example.com").profile(instructorProfile).build();
        var page = new PageImpl<>(List.of(instructor), pageable, 1);

        when(instructorRepository.findByFullNameContainingIgnoreCase("john", pageable)).thenReturn(page);

        var response = instructorService.findByFullNameContainingIgnoreCase("john", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(instructor.getId(), response.getContent().get(0).id());
        assertEquals(instructor.getEmail(), response.getContent().get(0).email());
        assertEquals(instructor.getFullName(), response.getContent().get(0).fullName());
        assertEquals(instructorProfile.getId(), response.getContent().get(0).instructorProfileId());

        verify(instructorRepository).findByFullNameContainingIgnoreCase("john", pageable);
    }

    @Test
    void shouldGetInstructor() {
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").build();
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("johndoe@example.com").profile(instructorProfile).build();
    
        when(instructorRepository.findById(instructor.getId())).thenReturn(Optional.of(instructor));

        var response = instructorService.getInstructor(instructor.getId());

        assertNotNull(response);
        assertEquals(instructor.getId(), response.id());
        assertEquals(instructor.getEmail(), response.email());
        assertEquals(instructor.getFullName(), response.fullName());
        assertEquals(instructorProfile.getId(), response.instructorProfileId());

        verify(instructorRepository).findById(instructor.getId());
    }
}
