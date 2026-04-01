package programacionWeb.taller1.services;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import programacionWeb.taller1.api.dto.StudentDtos.StudentCreateRequest;
import programacionWeb.taller1.api.dto.StudentDtos.StudentResponse;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.repositories.StudentRepository;
import programacionWeb.taller1.services.mapper.StudentMapper;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    private final StudentMapper studentMapper;
    private final StudentRepository studentRepository;

    @Override
    @Transactional
    public StudentResponse createStudent(StudentCreateRequest request){
        Student student = studentMapper.toEntity(request);

        student.setCreatedAt(Instant.now());

        Student saved = studentRepository.save(student);
        return studentMapper.toResponse(saved);
    }

     @Override
    @Transactional(readOnly = true)
    public StudentResponse getStudentById(UUID id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        return studentMapper.toResponse(student);
    }

     @Override
    @Transactional
    public StudentResponse updateStudent(UUID id, StudentCreateRequest request){
        Student existingStudent = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        
        existingStudent.setFullName(request.fullName());
        existingStudent.setEmail(request.email());
        existingStudent.setUpdatedAt(Instant.now());

        Student saved = studentRepository.save(existingStudent);

        return studentMapper.toResponse(saved);
    }

     @Override
    @Transactional
    public void delete(UUID id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado"));
        studentRepository.delete(student);
    }

     @Override
    @Transactional(readOnly = true)
    public Page<StudentResponse> findByFullNameContainingIgnoreCase(String fullName, Pageable pageable){
        Page<Student> students = studentRepository.findByFullNameContainingIgnoreCase(fullName, pageable);
        return students.map(studentMapper::toResponse);
    }

     @Override
    @Transactional(readOnly = true)
    public Optional<StudentResponse> findByEmail(String email){
        return studentRepository.findByEmail(email).map(studentMapper::toResponse);
    }


     @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email){
        return studentRepository.existsByEmail(email);
    }
}