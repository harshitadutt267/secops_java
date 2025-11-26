import java.lang.reflect.Field;

public class ReflectionAvoidIncreasingRecordFieldAccessTest {
    record Person(String name) {}
    public static void main(String[] args) throws Exception {
        Field field = Person.class.getDeclaredFields()[0];
        field.setAccessible(true); // Noncompliant: increases accessibility of record field
    }
}
