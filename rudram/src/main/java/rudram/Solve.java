package rudram;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity //marks the class as a type that JPA maps to database records.
public class Solve {

    public enum Penalty {
        NONE,
        PLUS_TWO,
        DNF
    }
    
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

    @Enumerated(EnumType.STRING)
    public Penalty getPenalty() {
        return penalty;
    }

    private Penalty penalty;
    private Integer timeMs;
    private String scramble;
    private Instant createdAt;
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }
}
