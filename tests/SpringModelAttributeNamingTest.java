import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringModelAttributeNamingTest {
    @GetMapping("/bad")
    public String badModelAttribute(@ModelAttribute("123name") String name) { // BAD: not a valid Java identifier (should trigger the rule)
        return name;
    }
    @GetMapping("/bad2")
    public String badModelAttribute2(@ModelAttribute("user-name") String userName) { // BAD: not a valid Java identifier (should trigger the rule)
        return userName;
    }
}
