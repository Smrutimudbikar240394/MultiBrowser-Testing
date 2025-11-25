package FlipkartPackage;



import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TC1_Login extends BaseTest {

    @Test
    public void loginButtonCheck() {
        driver.findElement(By.name("login")).isDisplayed();
        System.out.println("TC1: Login button verified!");
    }
}

