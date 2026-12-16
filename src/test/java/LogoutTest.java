
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class LogoutTest {

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Logout Test");
    }

    @Test
    public void successfulLogout() {
        User u = new User();
        Assert.assertTrue(u.logout());
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Logout Test");
    }
}