package programacionWeb.taller1.services;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.api.dto.CourseDtos.CourseCreateRequest;
import programacionWeb.taller1.api.dto.CourseDtos.CourseResponse;

public interface CourseService {
    CourseResponse createCourse(CourseCreateRequest request, UUID instructorId);
    CourseResponse getCourseById(UUID id);
    CourseResponse updateCourse(UUID id, CourseCreateRequest request);
    void deleteCourse(UUID id);
    Page<CourseResponse> findByActiveTrue(Pageable pageable);
    Page<CourseResponse> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    Page<CourseResponse> findByInstructor_FullName(String fullName, Pageable pageable);
    Page<CourseResponse> findByInstructor_id(UUID instructorId, Pageable pageable);
    Page<CourseResponse> findByStatus(String status, Pageable pageable);
    Page<CourseResponse> findByInstructor_IdAndStatus(UUID instructorId, String status, Pageable pageable);
    Page<CourseResponse> findActiveCoursesByStatus(String status, Pageable pageable);
}
