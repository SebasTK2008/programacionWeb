package programacionWeb.taller1.entities;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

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

    @Column(name="title", nullable=  false)
    private String title;

    @Column(name="status", nullable=  false)
    private String status;

    @Column( nullable=  false)
    private boolean active;

    @Column(name="created_at", nullable=  false)
    private Instant createdAt ;

    @Column(name="updated_at", nullable=  false)
    private Instant updatedAt;

    @OneToMany(mappedBy = "course")
    private Set<Assessment> assessments;

    @OneToMany(mappedBy = "course")
    private Set<Enrollment> enrollments;

    @OneToMany(mappedBy = "course")
    private Set<Lesson> lessons;

    @ManyToOne
    @JoinColumn(name="Instructor_id", referencedColumnName = "id", nullable = false)
    private Instructor instructor;
}
