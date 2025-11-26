import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class AvoidOptionalRestParameterScalarTypeTest {
    @GetMapping("/test")
    public String test(@RequestParam(required = false) int pageNumber) {
        return "Page: " + pageNumber;
    }
}