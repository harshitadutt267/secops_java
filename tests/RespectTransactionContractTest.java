import org.springframework.test.context.transaction.BeforeTransaction;
import org.springframework.test.context.transaction.AfterTransaction;

public class RespectTransactionContractTest {
    @BeforeTransaction
    public void beforeTx() {
        // Noncompliant: method must respect Spring's contract
    }
    @AfterTransaction
    public void afterTx() {
        // Noncompliant: method must respect Spring's contract
    }
}
