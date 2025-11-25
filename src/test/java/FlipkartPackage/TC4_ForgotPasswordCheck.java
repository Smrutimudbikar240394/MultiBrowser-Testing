package FlipkartPackage;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TC4_ForgotPasswordCheck extends BaseTest {

    @Test
    public void forgotPasswordLinkCheck() {
        boolean isDisplayed = driver.findElement(By.linkText("Forgotten password?")).isDisplayed();
        System.out.println("TC4: Forgotten password link displayed? " + isDisplayed);
    }
}
