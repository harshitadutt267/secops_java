import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SpringControllerVsRestControllerTest {
    @GetMapping("/hello")
    public String hello() {
        // BAD: Should use @RestController for REST endpoint (should trigger the rule)
        return "Hello";
    }
}
