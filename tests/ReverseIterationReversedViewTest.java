import java.util.List;
import java.util.ArrayList;

public class ReverseIterationReversedViewTest {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            list.add(i);
        }
        // Noncompliant: reverse iteration using index
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.println(list.get(i));
        }
    }
}
