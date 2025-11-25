package FlipkartPackage;



import org.testng.Assert;
import org.testng.annotations.Test;

public class TC3_VerifyTitle extends BaseTest {

    @Test
    public void titleCheck() {
        String title = driver.getTitle();
        System.out.println("Page Title = " + title);
        Assert.assertTrue(title.contains("Facebook"), "Title mismatch!");
    }
}

