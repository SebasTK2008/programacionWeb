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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Instructors")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Instructor{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name="full_Name", nullable = false)
    private String fullName;
    
    @Column(name="created_at", nullable = false)
    private Instant createdAt ;

    @Column(name="updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "instructor")
    @Builder.Default
    private Set<Course> courses = new HashSet<>();

    @OneToOne(mappedBy = "instructor")
    private InstructorProfile profile;

    public void addCourse(Course c){
        courses.add(c);
        c.setInstructor(this);
    }
}
