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
import org.springframework.data.domain.PageImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.Instant;
import java.util.UUID;
import java.util.Optional;
import java.util.List;

import programacionWeb.taller1.api.dto.InstructorProfileDtos.*;
import programacionWeb.taller1.services.mapper.InstructorProfileMapper;
import programacionWeb.taller1.repositories.InstructorProfileRepository;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.entities.Instructor;
import programacionWeb.taller1.entities.InstructorProfile;

@ExtendWith(MockitoExtension.class)
public class InstructorProfileServiceImplTest {

    @Mock
    private InstructorRepository instructorRepository;
    @Mock
    private InstructorProfileRepository instructorProfileRepository;

    @InjectMocks
    private InstructorProfileServiceImpl instructorProfileService;

    @Spy
    private InstructorProfileMapper instructorProfileMapper = Mappers.getMapper(InstructorProfileMapper.class);

    @Test
    void shouldCreateInstructorProfileAndReturnResponseDto() {
        var instructorId = UUID.randomUUID();
        var instructorProfileId = UUID.randomUUID();

        var request = new InstructorProfileCreateRequest("1234567890", "Bio example");
        var instructor = Instructor.builder().id(instructorId).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
    
        when(instructorProfileRepository.save(any())).thenAnswer(invocation -> {
            InstructorProfile profile = invocation.getArgument(0);
            profile.setId(instructorProfileId);
            return profile;
        });
        when(instructorRepository.findById(instructorId)).thenReturn(Optional.of(instructor));


        var response = instructorProfileService.createInstructorProfile(request, instructorId);

        assertNotNull(response);
        assertEquals(instructorProfileId, response.id());
        assertEquals(request.phoneNumber(), response.phoneNumber());
        assertEquals(request.bio(), response.bio());
        assertEquals(instructor.getId(), response.instructorId());

        verify(instructorRepository).findById(instructorId);
        verify(instructorProfileRepository).save(any(InstructorProfile.class));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var instructorProfile = InstructorProfile.builder().id(id).phoneNumber("1234567890").bio("Bio example").instructor(instructor).build();

        when(instructorProfileRepository.findById(id)).thenReturn(Optional.of(instructorProfile));

        instructorProfileService.delete(id);

        verify(instructorProfileRepository).findById(id);
        verify(instructorProfileRepository).delete(instructorProfile);
    }

    @Test
    void shouldExistsByPhoneNumber() {
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").instructor(instructor).build();

        when(instructorProfileRepository.existsByPhoneNumber(instructorProfile.getPhoneNumber())).thenReturn(true);

        var response = instructorProfileService.existsByPhoneNumber(instructorProfile.getPhoneNumber());

        assertEquals(true, response);
        verify(instructorProfileRepository).existsByPhoneNumber(instructorProfile.getPhoneNumber());
    }

    @Test
    void shouldFindByInstructorFullNameIgnoreCase() {
        var pageable = PageRequest.of(0, 10);

        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").instructor(instructor).build();
        var page = new PageImpl<>(List.of(instructorProfile), pageable, 1);

        when(instructorProfileRepository.findByInstructor_FullNameIgnoreCase("john doe", pageable)).thenReturn(page);

        var response = instructorProfileService.findByInstructorFullNameIgnoreCase("john doe", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(instructorProfile.getId(), response.getContent().get(0).id());
        assertEquals(instructorProfile.getPhoneNumber(), response.getContent().get(0).phoneNumber());
        assertEquals(instructorProfile.getBio(), response.getContent().get(0).bio());
        assertEquals(instructor.getId(), response.getContent().get(0).instructorId());

        verify(instructorProfileRepository).findByInstructor_FullNameIgnoreCase("john doe", pageable);
    }

    @Test
    void shouldFindByPhoneNumber() {
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").instructor(instructor).build();

        when(instructorProfileRepository.findByPhoneNumber(instructorProfile.getPhoneNumber())).thenReturn(Optional.of(instructorProfile));

        var response = instructorProfileService.findByPhoneNumber(instructorProfile.getPhoneNumber()).orElseThrow();

        assertEquals(instructorProfile.getId(), response.id());
        assertEquals(instructorProfile.getPhoneNumber(), response.phoneNumber());
        assertEquals(instructorProfile.getBio(), response.bio());
        assertEquals(instructor.getId(), response.instructorId());

        verify(instructorProfileRepository).findByPhoneNumber(instructorProfile.getPhoneNumber());
    }

    @Test
    void shouldGetInstructorProfile() {
        var instructor = Instructor.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build();
        var instructorProfile = InstructorProfile.builder().id(UUID.randomUUID()).phoneNumber("1234567890").bio("Bio example").instructor(instructor).build();

        when(instructorProfileRepository.findById(instructorProfile.getId())).thenReturn(Optional.of(instructorProfile));

        var response = instructorProfileService.getInstructorProfile(instructorProfile.getId());

        assertNotNull(response);
        assertEquals(instructorProfile.getId(), response.id());
        assertEquals(instructorProfile.getPhoneNumber(), response.phoneNumber());
        assertEquals(instructorProfile.getBio(), response.bio());
        assertEquals(instructor.getId(), response.instructorId());

        verify(instructorProfileRepository).findById(instructorProfile.getId());
    }
}
