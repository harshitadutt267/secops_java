import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringPathVariableAnnotationTest {
    @GetMapping("/users/{id}")
    public String getUser(Long id) { // BAD: missing @PathVariable (should trigger the rule)
        return "User: " + id;
    }
}
