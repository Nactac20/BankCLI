import exceptions.AuthenticationException;
import exceptions.UserAlreadyExistsException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

class UserManagerTest {
    @Test
    void testRegisterUser() {
        UserManager userManager = new UserManager();
        assertDoesNotThrow(() -> userManager.registerUser("testUser", "testPassword"));
        assertThrows(UserAlreadyExistsException.class, () -> userManager.registerUser("testUser", "anotherPassword"));
    }

    @Test
    void testAuthenticateUser() throws UserAlreadyExistsException, AuthenticationException {
        UserManager userManager = new UserManager();
        userManager.registerUser("testUser", "testPassword");

        User user = userManager.authenticateUser("testUser", "testPassword");
        assertNotNull(user);
        assertEquals("testUser", user.getUsername());

        assertThrows(AuthenticationException.class, () -> userManager.authenticateUser("testUser", "wrongPassword"));
        assertThrows(AuthenticationException.class, () -> userManager.authenticateUser("wrongUser", "testPassword"));
    }
}