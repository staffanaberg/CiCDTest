package userTest;

import org.junit.jupiter.api.Test;
import user.User;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {

    @Test
    public void testUser() {
        User user = new User("text", "text2");
    }

    @Test
    public void testUserName() {
        User user = new User("Staffan", "text2");
        String expected = "Staffan";
        String actual = user.getUserName();

        assertEquals(expected, actual);
    }

    @Test
    public void testPassword() {
        User user = new User("Staffan", "myPassword");
        String expected = "myPassword";
        String actual = user.getPassword();

        assertEquals(expected, actual);
    }
    @Test
    public void testSetUserName() {
        User user = new User("Staffan", "text 34");
        user.setUserName("AlanT");
        String expected = "AlanT";
        String actual = user.getUserName();

        assertEquals(expected, actual);
    }

}
