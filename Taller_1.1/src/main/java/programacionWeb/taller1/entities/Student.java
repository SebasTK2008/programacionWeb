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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Students")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "student")
    @Builder.Default
    private Set<Assessment> assessments = new HashSet<>();

    @OneToMany(mappedBy = "student")
    @Builder.Default
    private Set<Enrollment> enrollments = new HashSet<>();

    public void addEnrollment(Enrollment e){
        enrollments.add(e);
        e.setStudent(this);
    }

    public void addAssessment(Assessment a){
        assessments.add(a);
        a.setStudent(this);
    }
}
