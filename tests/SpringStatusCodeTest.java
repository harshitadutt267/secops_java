import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringStatusCodeTest {
    @GetMapping("/test")
    public ResponseEntity<String> getTest() {
        // BAD: Always returns 200 OK, even on error (should trigger the rule)
        return ResponseEntity.ok("data");
    }
}
