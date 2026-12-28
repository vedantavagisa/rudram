package rudram;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolveService {

    private final SolveRepository repository;

    public SolveService(SolveRepository repository) {
        this.repository = repository;
    }

    public List<Solve> getAllSolves() {
        return repository.findAll();
    }
}