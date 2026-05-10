import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class UserTest {
    @Test
    void testUserCreation() {
        User user = new User("testUser", "testPassword");
        assertEquals("testUser", user.getUsername());
    }

    @Test
    void testCheckPassword() {
        User user = new User("testUser", "testPassword");
        assertTrue(user.checkPassword("testPassword"));
        assertFalse(user.checkPassword("wrongPassword"));
    }
}