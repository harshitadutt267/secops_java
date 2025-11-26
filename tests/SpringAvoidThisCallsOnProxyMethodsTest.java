import org.springframework.transaction.annotation.Transactional;

public class SpringAvoidThisCallsOnProxyMethodsTest {
    @Transactional
    public void doSomething() {
        this.doOther(); // Noncompliant: triggers the rule
    }

    @Transactional
    public void doOther() {
        // ...
    }

    public static void main(String[] args) {
        new SpringAvoidThisCallsOnProxyMethodsTest().doSomething();
    }
}
