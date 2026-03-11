package programacionWeb.taller1.entities;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;
import java.util.HashSet;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Course")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="title", nullable = false, unique = true)
    private String title;

    @Column(name="status", nullable = false)
    private String status;

    @Column( nullable = false)
    private boolean active;

    @Column(name="created_at", nullable = false)
    private Instant createdAt ;

    @Column(name="updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "course")
    @Builder.Default
    private Set<Assessment> assessments = new HashSet<>();

    @OneToMany(mappedBy = "course")
    @Builder.Default
    private Set<Enrollment> enrollments = new HashSet<>();

    @OneToMany(mappedBy = "course")
    @Builder.Default
    private Set<Lesson> lessons = new HashSet<>();

    @ManyToOne
    @JoinColumn(name="Instructor_id", referencedColumnName = "id")
    private Instructor instructor;

    public void addEnrollment(Enrollment e) {
        enrollments.add(e);
        e.setCourse(this);
    }

    public void addAssessment(Assessment a){
        assessments.add(a);
        a.setCourse(this);
    }

    public void addLesson(Lesson l){
        lessons.add(l);
        l.setCourse(this);
    }
}
