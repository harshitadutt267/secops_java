import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseBody;

@RestController
public class SpringSuperfluousResponseBodyTest {
    @GetMapping("/hello")
    @ResponseBody // BAD: Superfluous in @RestController (should trigger the rule)
    public String hello() {
        return "Hello";
    }
}
