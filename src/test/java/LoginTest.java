
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LoginTest {

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Login Test");
    }

    @Test
    public void validLogin() {
        User u = new User();
        Assert.assertTrue(u.login("tuffy", "deep"));
    }

    @Test
    public void invalidLogin() {
        User u = new User();
        Assert.assertFalse(u.login("admin", "wrong"));
    }

    @Test
    public void blankLogin() {
        User u = new User();
        Assert.assertFalse(u.login("", ""));
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Login Test");
    }
}