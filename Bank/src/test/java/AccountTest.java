import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountTest {
    @Test
    void testDeposit() {
        Account account = new Account();
        account.deposit(new BigDecimal("100.00"));
        assertEquals(new BigDecimal("100.00"), account.getBalance());
    }

    @Test
    void testWithdraw() {
        Account account = new Account();
        account.deposit(new BigDecimal("100.00"));
        account.withdraw(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("50.00"), account.getBalance());
    }

    @Test
    void testWithdrawInsufficientFunds() {
        Account account = new Account();
        account.deposit(new BigDecimal("50.00"));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(new BigDecimal("100.00")));
    }
}