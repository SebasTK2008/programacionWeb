package programacionWeb.taller1.services;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import programacionWeb.taller1.api.dto.CourseDtos.CourseCreateRequest;
import programacionWeb.taller1.api.dto.CourseDtos.CourseResponse;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Instructor;
import programacionWeb.taller1.repositories.CourseRepository;
import programacionWeb.taller1.repositories.InstructorRepository;
import programacionWeb.taller1.services.mapper.CourseMapper;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final CourseMapper courseMapper;

    @Override
    @Transactional
    public CourseResponse createCourse(CourseCreateRequest request, UUID instructorId) {
        Course course = courseMapper.toEntity(request);
        course.setCreatedAt(Instant.now());
        Instructor instructor = instructorRepository.findById(instructorId).orElseThrow(() -> new IllegalArgumentException("Instructor no encontrado"));

        course.setInstructor(instructor);
        Course saved = courseRepository.save(course);

        return courseMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getCourse(UUID id) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
        return courseMapper.toResponse(course);
    }

    @Override
    @Transactional
    public CourseResponse updateCourse(UUID id, CourseCreateRequest request) {
        Course existingCourse = courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
        
        existingCourse.setTitle(request.title());
        existingCourse.setStatus(request.status());
        existingCourse.setActive(request.active());
        existingCourse.setUpdatedAt(Instant.now());

        Course saved = courseRepository.save(existingCourse);

        return courseMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Course course= courseRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));
        courseRepository.delete(course);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByActiveTrue(Pageable pageable) {
        return courseRepository.findByActiveTrue(pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable) {
        return courseRepository.findByTitleContainingIgnoreCase(title, pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByInstructorFullName(String fullName, Pageable pageable) {
        return courseRepository.findByInstructor_FullName(fullName, pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByInstructorId(UUID instructorId, Pageable pageable) {
        return courseRepository.findByInstructor_Id(instructorId, pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByStatus(String status, Pageable pageable) {
        Page<CourseResponse> courses = courseRepository.findByStatus(status, pageable).map(courseMapper::toResponse);
        return courses;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findByInstructorIdAndStatus(UUID instructorId, String status, Pageable pageable) {
        return courseRepository.findByInstructor_IdAndStatus(instructorId, status, pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findActiveCoursesByStatus(String status, Pageable pageable) {
        return courseRepository.findActiveCoursesByStatus(status, pageable).map(courseMapper::toResponse);
    }
}
