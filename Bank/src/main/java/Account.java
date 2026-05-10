import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.math.BigDecimal;

public class Account {
    private BigDecimal balance;
    private List<String> operationHistory;

    public Account() {
        this.balance = BigDecimal.ZERO;
        this.operationHistory = new ArrayList<>();
    }

    public void deposit(BigDecimal amount) throws IllegalArgumentException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Вы не можете пополнить баланс на ноль или меньше.");
        }
        balance = balance.add(amount);
        String message = "Пополнение: +" + amount + ". Баланс: " + balance + ".";
        operationHistory.add(message);
        System.out.println(message);
    }

    public void withdraw(BigDecimal amount) throws IllegalArgumentException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Вы не можете снять меньше нуля");
        }
        if (amount.compareTo(balance) > 0) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        balance = balance.subtract(amount);
        String message = "Снятие: -" + amount + ". " + "Баланс: " + balance + ".";
        operationHistory.add(message);
        System.out.println(message);
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getOperationHistory() {
        return Collections.unmodifiableList(operationHistory);
    }
}