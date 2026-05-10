import exceptions.AuthenticationException;
import exceptions.UserAlreadyExistsException;
import java.util.HashMap;
import java.util.Map;

public class UserManager {
    private final Map<String, User> users;

    public UserManager() {
        this.users = new HashMap<>();
    }

    public void registerUser(String username, String password) throws UserAlreadyExistsException {
        if (users.containsKey(username)) {
            throw new UserAlreadyExistsException("Пользователь с таким логином уже существует.");
        }
        users.put(username, new User(username, password));
    }

    public User authenticateUser(String username, String password) throws AuthenticationException {
        User user = users.get(username);
        if (user == null || !user.checkPassword(password)) {
            throw new AuthenticationException("Неверный логин или пароль.");
        }
        return user;
    }
}