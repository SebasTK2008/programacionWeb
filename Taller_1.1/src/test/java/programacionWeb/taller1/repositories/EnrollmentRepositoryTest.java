package programacionWeb.taller1.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;
import org.springframework.data.domain.Pageable;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Enrollment;
import programacionWeb.taller1.entities.Student;
import programacionWeb.taller1.api.dto.EnrollmentDtos.CourseEnrollmentStatsResponse;

class EnrollmentRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private EnrollmentRepository enrollmentRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("Enrollment: guarda correctamente")
    void shouldSave() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var saved = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStatus()).isEqualTo("Pending");
        assertThat(saved.getStudent()).isNotNull();
        assertThat(saved.getStudent().getId()).isEqualTo(student.getId());
        assertThat(saved.getCourse()).isNotNull();
        assertThat(saved.getCourse().getId()).isEqualTo(course.getId());
    }

    @Test
    @DisplayName("Enrollment: borra correctamente")
    void shouldDelete() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student).build());

        // When
        enrollmentRepository.delete(enrollment);

        // Then
        assertThat(enrollmentRepository.findById(enrollment.getId())).isNotPresent();
        assertThat(studentRepository.findById(student.getId())).isPresent();
        assertThat(courseRepository.findById(course.getId())).isPresent();
    }

    @Test
    @DisplayName("Enrollment: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student).build());
        enrollment.setStatus("Cancelled");

        // When
        var updated = enrollmentRepository.save(enrollment);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(enrollment.getId());
        assertThat(updated.getStatus()).isEqualTo("Cancelled");
    }

    @Test
    @DisplayName("Enrollment: encuentra por ID")
    void shouldFindById() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student).build());

        // When
        var found = enrollmentRepository.findById(enrollment.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(enrollment.getId());
    }

    @Test
    @DisplayName("Enrollment: encuentra todos los registros")
    void shouldFindAll() {
        // Given
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var enrollment1 = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student1).build());
        var enrollment2 = enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course).student(student2).build());

        // When
        var found = enrollmentRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getId).containsExactlyInAnyOrder(enrollment1.getId(), enrollment2.getId());
    }

    @Test
    @DisplayName("Enrrolment: Conteo de estudiantes inscritos por curso")
    void shouldCountEnrollmentsByCourse() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var course2 = courseRepository.save(Course.builder().title("Python Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        var student3 = studentRepository.save(Student.builder().fullName("Michael Morales").email("champ.morales@example.com").createdAt(Instant.now()).build());
        enrollmentRepository.save(Enrollment.builder().status("Pending").course(course1).student(student1).build());
        enrollmentRepository.save(Enrollment.builder().status("Pending").course(course1).student(student2).build());
        enrollmentRepository.save(Enrollment.builder().status("Pending").course(course2).student(student3).build());

        // When
        var stats = enrollmentRepository.countEnrollmentsByCourse(Pageable.ofSize(2)).getContent();

        // Then
        assertThat(stats).hasSize(2);
        assertThat(stats).containsExactly(
                new CourseEnrollmentStatsResponse(course1.getId(), "Java Course", 2L),
                new CourseEnrollmentStatsResponse(course2.getId(), "Python Course", 1L)
        );
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por ID de curso")
    void shouldFindByCourse_Id() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student1).build());
        enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course).student(student2).build());

        // When
        var found = enrollmentRepository.findByCourse_Id(course.getId(), Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getStudent).extracting(Student::getFullName).containsExactlyInAnyOrder("John Doe", "Jane Doe");
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por título de curso")
    void shouldFindByCourse_Title() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student1).build());
        enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course).student(student2).build());

        // When
        var found = enrollmentRepository.findByCourse_Title("Java Course", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getStudent).extracting(Student::getFullName).containsExactlyInAnyOrder("John Doe", "Jane Doe");
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por fecha de inscripción posterior a")
    void shouldFindByEnrolledAtAfter() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now().minusSeconds(7200)).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Confirmed").course(course).student(student1).enrolledAt(Instant.now()).build());

        // When
        var found = enrollmentRepository.findByEnrolledAtAfter(Instant.now().minusSeconds(3600), Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Enrollment::getId).containsExactly(enrollment.getId());
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por fecha de inscripción entre dos fechas")
    void shouldFindByEnrolledAtBetween() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now().minusSeconds(7200)).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Confirmed").course(course).student(student1).enrolledAt(Instant.now().minusSeconds(2000)).build());

        // When
        var found = enrollmentRepository.findByEnrolledAtBetween(Instant.now().minusSeconds(3600), Instant.now(), Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Enrollment::getId).containsExactly(enrollment.getId());
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por estado")
    void shouldFindByStatus() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Doe").email("jane.doe@example.com").createdAt(Instant.now()).build());
        var enrollment1 = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student1).build());
        var enrollment2 = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student2).build());

        // When
        var found = enrollmentRepository.findByStatus("Pending", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getId).containsExactlyInAnyOrder(enrollment1.getId(), enrollment2.getId());
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por nombre completo del estudiante")
    void shouldFindByStudent_FullName() {

    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por ID de estudiante")
    void shouldFindByStudent_Id() {
        // Given
        var course1 = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var course2 = courseRepository.save(Course.builder().title("Python Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var enrollment1 = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course1).student(student).build());
        var enrollment2 = enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course2).student(student).build());

        // When
        var found = enrollmentRepository.findByStudent_Id(student.getId(), Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getId).containsExactlyInAnyOrder(enrollment1.getId(), enrollment2.getId());
        assertThat(found).extracting(Enrollment::getCourse).extracting(Course::getTitle).containsExactlyInAnyOrder("Java Course", "Python Course");
        assertThat(found).extracting(Enrollment::getStudent).extracting(Student::getId).containsOnly(student.getId());
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por ID de estudiante e ID de curso")
    void shouldFindByStudent_IdAndCourse_Id() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var enrollment1 = enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course).student(student).build());
        var enrollment2 = enrollmentRepository.save(Enrollment.builder().status("Pending").course(course).student(student).build());

        // When
        var found = enrollmentRepository.findByStudent_IdAndCourse_Id(student.getId(), course.getId(), Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Enrollment::getId).containsExactlyInAnyOrder(enrollment1.getId(), enrollment2.getId());
    }

    @Test
    @DisplayName("Enrrolment: Encuentra inscripciones por ID de estudiante y estado")
    void shouldFindByStudent_IdAndStatus() {
        // Given
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var enrollment = enrollmentRepository.save(Enrollment.builder().status("Cancelled").course(course).student(student).build());

        // When
        var found = enrollmentRepository.findByStudent_IdAndStatus(student.getId(), "Cancelled", Pageable.ofSize(1));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Enrollment::getId).containsExactly(enrollment.getId());
    }
}
