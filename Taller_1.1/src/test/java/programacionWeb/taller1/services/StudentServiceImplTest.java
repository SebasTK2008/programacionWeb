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

import java.util.UUID;
import java.util.Optional;
import java.util.List;

import programacionWeb.taller1.api.dto.StudentDtos.*;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.services.mapper.StudentMapper;
import programacionWeb.taller1.entities.Student;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Spy
    private StudentMapper studentMapper = Mappers.getMapper(StudentMapper.class);

    @Test
    void shouldCreateStudentAndReturnResponseDto() {
        var studentId = UUID.randomUUID();

        var request = new StudentCreateRequest("John Doe", "john.doe@example.com");
    
        when(studentRepository.save(any())).thenAnswer(invocation -> {
            Student e = invocation.getArgument(0);
            e.setId(studentId);
            return e;
        });

        var response = studentService.createStudent(request);

        assertNotNull(response);
        assertEquals(studentId, response.id());
        assertEquals(request.fullName(), response.fullName());
        assertEquals(request.email(), response.email());

        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void shouldDelete() {
        var id = UUID.randomUUID();

        var student = Student.builder().id(id).fullName("John Doe").email("john.doe@example.com").build();

        when(studentRepository.findById(id)).thenReturn(Optional.of(student));

        studentService.delete(id);

        verify(studentRepository).findById(id);
        verify(studentRepository).delete(student);
    }

    @Test
    void shouldExistsByEmail() {
        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").build();

        when(studentRepository.existsByEmail(student.getEmail())).thenReturn(true);

        boolean exists = studentService.existsByEmail(student.getEmail());

        assertEquals(true, exists);

        verify(studentRepository).existsByEmail(student.getEmail());
    }

    @Test
    void shouldFindByEmail() {
        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").build();

        when(studentRepository.findByEmail(student.getEmail())).thenReturn(Optional.of(student));

        var response = studentService.findByEmail(student.getEmail());

        assertEquals(true, response.isPresent());
        assertEquals(student.getId(), response.get().id());
        assertEquals(student.getFullName(), response.get().fullName());
        assertEquals(student.getEmail(), response.get().email());

        verify(studentRepository).findByEmail(student.getEmail());
    }

    @Test
    void shouldFindByFullNameContainingIgnoreCase() {
        var pageable = PageRequest.of(0, 10);
        
        var student = Student.builder().id(UUID.randomUUID()).fullName("John Doe").email("john.doe@example.com").build();
        
        var page = new PageImpl<>(List.of(student), pageable, 1);

        when(studentRepository.findByFullNameContainingIgnoreCase("john", pageable)).thenReturn(page);

        var response = studentService.findByFullNameContainingIgnoreCase("john", pageable);

        assertNotNull(response);
        assertEquals(1, response.getTotalElements());
        assertEquals(student.getId(), response.getContent().get(0).id());
        assertEquals(student.getFullName(), response.getContent().get(0).fullName());
        assertEquals(student.getEmail(), response.getContent().get(0).email());

        verify(studentRepository).findByFullNameContainingIgnoreCase("john", pageable);
    }

    @Test
    void shouldGetStudentById() {
        var id = UUID.randomUUID();

        var student = Student.builder().id(id).fullName("John Doe").email("john.doe@example.com").build();

        when(studentRepository.findById(id)).thenReturn(Optional.of(student));

        var response = studentService.getStudentById(id);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals(student.getFullName(), response.fullName());
        assertEquals(student.getEmail(), response.email());

        verify(studentRepository).findById(id);
    }

    @Test
    void shouldUpdateStudent() {
        var id = UUID.randomUUID();

        var existingStudent = Student.builder().id(id).fullName("John Doe").email("john.doe@example.com").build();

        var updatedStudent = new StudentCreateRequest("Jane Doe", "jane.doe@example.com");

        when(studentRepository.findById(id)).thenReturn(Optional.of(existingStudent));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        var response = studentService.updateStudent(id, updatedStudent);

        assertNotNull(response);
        assertEquals(id, response.id());
        assertEquals(updatedStudent.fullName(), response.fullName());
        assertEquals(updatedStudent.email(), response.email());

        verify(studentRepository).findById(id);
        verify(studentRepository).save(any(Student.class));
    }
}
