package rudram;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;

@Entity //marks the class as a type that JPA maps to database records.
public class Solve {

    public Solve() {

    }

    public Integer getTimeMs() {
        return timeMs;
    }

    public String getScramble() {
        return scramble;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    private Integer timeMs;
    private String scramble;
    private Instant createdAt;
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }
}
