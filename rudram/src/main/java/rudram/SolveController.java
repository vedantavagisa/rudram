package rudram;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SolveController {

    private final SolveService service;

    public SolveController(SolveService service) {
        this.service = service;
    }

    @GetMapping("/api/solves")
    public List<Solve> getAllSolves() {
        return service.getAllSolves();
    }
}