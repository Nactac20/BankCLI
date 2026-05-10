import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        UserManager userManager = new UserManager();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Вас приветствует NactacBank!");

        boolean running = true;
        while (running) {
            System.out.println("Выберите действие: ");
            System.out.println("1. Регистрация");
            System.out.println("2. Вход");
            System.out.println("3. Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> Handlers.handleRegistration(userManager, scanner);
                case 2 -> Handlers.handleLogin(userManager, scanner);
                case 3 -> {
                    System.out.println("Выход из программы. Чао-какао!");
                    running = false;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
    public static void showAccountMenu(Account account, Scanner scanner) {
        while (true) {
            System.out.println("Выберите действие: ");
            System.out.println("1. Просмотр баланса");
            System.out.println("2. Пополнить счет");
            System.out.println("3. Снять деньги");
            System.out.println("4. Просмотр истории операций");
            System.out.println("5. Выход");

            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> Handlers.handleViewBalance(account);
                case 2 -> Handlers.handleDeposit(account, scanner);
                case 3 -> Handlers.handleWithdraw(account, scanner);
                case 4 -> Handlers.handleViewHistory(account);
                case 5 -> {
                    System.out.println("Выход из аккаунта.");
                    return;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
}