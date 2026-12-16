import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class ProductsTest {

    @BeforeMethod
    public void beforeTest() {
        System.out.println("Before Products Test");
    }

    @Test
    public void addProduct() {
        Products p = new Products();
        p.addProduct("Laptop");
        Assert.assertEquals(p.getCartSize(), 1);
    }

    @Test
    public void removeProduct() {
        Products p = new Products();
        p.addProduct("Laptop");
        Assert.assertTrue(p.removeProduct("Laptop"));
    }

    @AfterMethod
    public void afterTest() {
        System.out.println("After Products Test");
    }
}