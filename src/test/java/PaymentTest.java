
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class PaymentTest {

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Payment Test");
    }

    @Test
    public void validPayment() {
        Payment p = new Payment();
        Assert.assertTrue(p.makePayment(1000));
    }

    @Test
    public void invalidPayment() {
        Payment p = new Payment();
        Assert.assertFalse(p.makePayment(0));
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Payment Test");
    }
}