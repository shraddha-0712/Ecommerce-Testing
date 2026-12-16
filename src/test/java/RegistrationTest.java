
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class RegistrationTest {

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Registration Test");
    }

    @Test
    public void validRegistration() {
        User u = new User();
        Assert.assertTrue(u.register("John", "12345"));
    }

    @Test
    public void blankRegistration() {
        User u = new User();
        Assert.assertFalse(u.register("", ""));
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Registration Test");
    }
}