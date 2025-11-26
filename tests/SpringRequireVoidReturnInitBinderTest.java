import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.servlet.ModelAndView;

public class SpringRequireVoidReturnInitBinderTest {
    @InitBinder
    public ModelAndView initBinder(WebDataBinder binder) {
        // BAD: Should return void, not ModelAndView
        return new ModelAndView();
    }
}