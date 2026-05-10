import exceptions.AuthenticationException;
import exceptions.UserAlreadyExistsException;
import java.math.BigDecimal;
import java.util.Scanner;

public class Handlers {
    public static void handleRegistration(UserManager userManager, Scanner scanner) {
        System.out.print("Введите логин: ");
        String regUsername = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String regPassword = scanner.nextLine();
        try {
            userManager.registerUser(regUsername, regPassword);
            System.out.println("Регистрация прошла успешно!");
        } catch (UserAlreadyExistsException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleLogin(UserManager userManager, Scanner scanner) {
        System.out.print("Введите логин: ");
        String loginUsername = scanner.nextLine();
        System.out.print("Введите пароль: ");
        String loginPassword = scanner.nextLine();
        try {
            User user = userManager.authenticateUser(loginUsername, loginPassword);
            System.out.println("Успешно!");
            App.showAccountMenu(user.getAccount(), scanner);
        } catch (AuthenticationException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleViewBalance(Account account) {
        System.out.println("Баланс: " + account.getBalance());
    }

    public static void handleDeposit(Account account, Scanner scanner) {
        System.out.print("Введите сумму для пополнения: ");
        BigDecimal depositAmount = scanner.nextBigDecimal();
        try {
            account.deposit(depositAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleWithdraw(Account account, Scanner scanner) {
        System.out.print("Введите сумму для снятия: ");
        BigDecimal withdrawAmount = scanner.nextBigDecimal();
        try {
            account.withdraw(withdrawAmount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleViewHistory(Account account) {
        System.out.println("История операций:");
        for (String operation : account.getOperationHistory()) {
            System.out.println(operation);
        }
    }
}