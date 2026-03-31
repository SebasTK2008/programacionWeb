package programacionWeb.taller1.services;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.StudentDtos.*;
import programacionWeb.taller1.api.dto.StudentDtos.StudentRequest;
import programacionWeb.taller1.api.dto.StudentDtos.StudentResponse;

public interface StudentService {
  
    StudentResponse createStudent(StudentRequest request);
    StudentResponse getStudentById(UUID id);
    StudentResponse updateStudent(UUID id, StudentRequest request);
    void deleteStudent(UUID id);
    Page<StudentResponse> searchStudents(String fullName, Pageable pageable);
    Optional<StudentResponse> findByEmail(String email);
    boolean existsByEmail(String email);
    
}
