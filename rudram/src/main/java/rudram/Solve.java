package rudram;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;

@Entity //marks the class as a type that JPA maps to database records.
public class Solve {

    public Long getId() {
        return id;
    }

    public void setID() {
        this.id = null;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private Integer timeMs;
    private String scramble;
    private Instant createdAt;
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
