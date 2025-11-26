import org.springframework.beans.factory.annotation.Autowired;

public class MyService {
    @Autowired
    public MyService(String a) {}
    
    @Autowired
    public MyService(Integer b) {}
}
