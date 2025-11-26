import java.util.*;

public class CollectionsUseReverseViewTest {
    public static void main(String[] args) {
        List<String> original = Arrays.asList("a", "b", "c");
        List<String> reversed = new ArrayList<>(original); // Noncompliant: copy
        Collections.reverse(reversed); // Noncompliant: reverse copy
        for (String s : reversed) {
            System.out.println(s);
        }
    }
}
