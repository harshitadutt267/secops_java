import javax.annotation.Nullable;

public class NullabilityAvoidRedundantNullabilityAnnotationsTest {
    @Nullable
    private String name;
    @Nullable
    public String getName() {
        return name;
    }
}