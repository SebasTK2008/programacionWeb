package programacionWeb.taller1.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;

import programacionWeb.taller1.entities.Assessment;
import programacionWeb.taller1.entities.Course;
import programacionWeb.taller1.entities.Student;

class AssessmentRepositoryTest extends AbstractRepositoryIT {

    @Autowired
    private AssessmentRepository assessmentRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("Assessment: guarda correctamente")
    void shouldSave() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var saved = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());

        // When/Then
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getType()).isEqualTo("Exam");
        assertThat(saved.getStudent().getId()).isEqualTo(student.getId());
        assertThat(saved.getCourse().getId()).isEqualTo(course.getId());
    }

    @Test
    @DisplayName("Assessment: borra correctamente")
    void shouldDelete() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        
        // When
        assessmentRepository.delete(assessment);
        
        // Then
        assertThat(assessmentRepository.findById(assessment.getId())).isNotPresent();
        assertThat(studentRepository.findById(student.getId())).isPresent();
        assertThat(courseRepository.findById(course.getId())).isPresent();
    }

    @Test
    @DisplayName("Assessment: actualiza correctamente")
    void shouldUpdate() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        assessment.setScore(90);
        assessment.setType("Updated Exam");

        // When
        var updated = assessmentRepository.save(assessment);

        // Then
        assertThat(updated).isNotNull();
        assertThat(updated.getId()).isEqualTo(assessment.getId());
        assertThat(updated.getScore()).isEqualTo(90);
        assertThat(updated.getType()).isEqualTo("Updated Exam");
    }

    @Test
    @DisplayName("Assessment: encuentra por ID")
    void shouldFindById() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());

        // When
        var found = assessmentRepository.findById(assessment.getId());

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(assessment.getId());
    }

    @Test
    @DisplayName("Assessment: encuentra todos los assessments")
    void shouldFindAll() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment1 = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        var assessment2 = assessmentRepository.save(Assessment.builder().score(90).type("Quiz").student(student).course(course).build());

        // When
        var found = assessmentRepository.findAll();

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment1.getId(), assessment2.getId());
        assertThat(found).extracting(Assessment::getStudent).extracting(Student::getId).containsOnly(student.getId());
        assertThat(found).extracting(Assessment::getCourse).extracting(Course::getId).containsOnly(course.getId());
    }

    @Test
    @DisplayName("Assessment: encuentra por ID del curso")
    void shouldFindByCourse_Id() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment1 = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        var assessment2 = assessmentRepository.save(Assessment.builder().score(90).type("Quiz").student(student).course(course).build());

        // When
        var found = assessmentRepository.findByCourse_Id(course.getId(), Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment1.getId(), assessment2.getId());
        assertThat(found).extracting(Assessment::getCourse).extracting(Course::getId).containsOnly(course.getId());
    }

    @Test
    @DisplayName("Assessment: encuentra por el nombre completo del estudiante")
    void shouldFindByStudent_FullName() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment1 = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        var assessment2 = assessmentRepository.save(Assessment.builder().score(90).type("Quiz").student(student).course(course).build());

        // When
        var found = assessmentRepository.findByStudent_FullName("John Doe", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment1.getId(), assessment2.getId());
        assertThat(found).extracting(Assessment::getStudent).extracting(Student::getId).containsOnly(student.getId());
    }

    @Test
    @DisplayName("Assessment: encuentra por el ID del estudiante y puntuación mayor o igual a un valor")
    void shouldFindByStudent_IdAndScoreGreaterThanEqual() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());
        var assessment2 = assessmentRepository.save(Assessment.builder().score(90).type("Quiz").student(student).course(course).build());

        // When
        var found = assessmentRepository.findByStudent_IdAndScoreGreaterThanEqual(student.getId(), 88, Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment2.getId());
        assertThat(found).extracting(Assessment::getStudent).extracting(Student::getId).containsOnly(student.getId());
        assertThat(found).extracting(Assessment::getScore).allMatch(score -> score >= 88);
    }

    @Test
    @DisplayName("Assessment: encuentra por el ID del estudiante y tipo de evaluación")
    void shouldFindByStudent_IdAndType() {
        // Given
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).build());

        // When
        var found = assessmentRepository.findByStudent_IdAndType(student.getId(), "Exam", Pageable.ofSize(1));

         // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment.getId());
        assertThat(found).extracting(Assessment::getStudent).extracting(Student::getId).containsOnly(student.getId());
        assertThat(found).extracting(Assessment::getType).containsOnly("Exam");

    }

    @Test
    @DisplayName("Assessment: encuentra por rango entre dos fechas")
    void shouldFindByTakenAtBetween() {
        // Given
        var instantNow = Instant.now();
        var student = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(instantNow).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(instantNow).status("Open").build());
        var assessment = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student).course(course).takenAt(instantNow.minusSeconds(2000)).build());

        // When
        var found = assessmentRepository.findByTakenAtBetween(instantNow.minusSeconds(3000), instantNow, Pageable.ofSize(1));

         // Then
        assertThat(found).hasSize(1);
        assertThat(found).extracting(Assessment::getId).containsExactly(assessment.getId());
        assertThat(found).extracting(Assessment::getTakenAt).allMatch(takenAt -> takenAt.isAfter(instantNow.minusSeconds(3000)) && takenAt.isBefore(instantNow));
    }

    @Test
    @DisplayName("Assessment: encuentra por tipo")
    void shouldFindByType() {
        // Given
        var student1 = studentRepository.save(Student.builder().fullName("John Doe").email("john.doe@example.com").createdAt(Instant.now()).build());
        var student2 = studentRepository.save(Student.builder().fullName("Jane Smith").email("jane.smith@example.com").createdAt(Instant.now()).build());
        var course = courseRepository.save(Course.builder().title("Java Course").active(true).createdAt(Instant.now()).status("Open").build());
        var assessment1 = assessmentRepository.save(Assessment.builder().score(85).type("Exam").student(student1).course(course).build());
        var assessment2 = assessmentRepository.save(Assessment.builder().score(90).type("Exam").student(student2).course(course).build());

        // When
        var found = assessmentRepository.findByType("Exam", Pageable.ofSize(2));

        // Then
        assertThat(found).hasSize(2);
        assertThat(found).extracting(Assessment::getId).containsExactlyInAnyOrder(assessment1.getId(), assessment2.getId());
        assertThat(found).extracting(Assessment::getType).containsOnly("Exam");
        assertThat(found).extracting(Assessment::getStudent).extracting(Student::getFullName).containsExactlyInAnyOrder("John Doe", "Jane Smith");
    }
}
