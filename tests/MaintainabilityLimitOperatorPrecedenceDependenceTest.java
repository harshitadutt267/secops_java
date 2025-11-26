public class MaintainabilityLimitOperatorPrecedenceDependenceTest {
    public static void main(String[] args) {
        int a = 1, b = 2, c = 3, d = 4, e = 5;
        // BAD: unclear precedence
        int result = a + b * c - d / e;
        boolean flag = a == 1 && b == 2 || c == 3 && d == 4;
    }
}