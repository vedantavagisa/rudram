package rudram;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SolveController {

    @GetMapping("/api/solves")
    public List<Solve> getEverything(){
        return repository.findAll();
    }


    public SolveController(SolveRepository obj) {
        this.repository = obj;
    }

    private final SolveRepository repository;
}
