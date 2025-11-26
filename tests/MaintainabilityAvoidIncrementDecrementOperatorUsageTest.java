public class MaintainabilityAvoidIncrementDecrementOperatorUsageTest {
    public static void main(String[] args) {
        int x = 1;
        int y = 2;
        // BAD: increment in method call
        foo(x++);
        // BAD: decrement in method call
        bar(y--);
        // BAD: increment in mixed expression
        int z = ++x + 5;
        // BAD: decrement in mixed expression
        int w = --y * 2;
    }
    static void foo(int a) {}
    static void bar(int b) {}
}