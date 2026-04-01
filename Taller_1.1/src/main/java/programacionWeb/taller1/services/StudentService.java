package programacionWeb.taller1.services;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.StudentDtos.*;

public interface StudentService {
    StudentResponse createStudent(StudentCreateRequest request);
    StudentResponse getStudentById(UUID id);
    StudentResponse updateStudent(UUID id, StudentCreateRequest request);
    void delete(UUID id);
    Page<StudentResponse> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable);
    Optional<StudentResponse> findByEmail(String email);
    boolean existsByEmail(String email);
}
