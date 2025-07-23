package patterns.testing.objectmother;


import org.junit.Test;

import static org.junit.Assert.*;

public class UserServiceTest {

    @Test
    public void testBasicUserHasEmail() {
        User user = UserMother.basicUser();

        assertNotNull(user.getEmail());
        assertEquals("juan@example.com", user.getEmail());
    }

    @Test
    public void testUserWithoutEmail() {
        User user = UserMother.userWithoutEmail();

        assertNull(user.getEmail());
    }

    @Test
    public void testCustomName() {
        User user = UserMother.userWithCustomName("Roberto");

        assertEquals("Roberto", user.getName());
    }
}
