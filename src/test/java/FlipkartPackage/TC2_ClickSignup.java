package FlipkartPackage;



import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TC2_ClickSignup extends BaseTest {

    @Test
    public void signupButtonClick() {
        driver.findElement(By.xpath("//a[text()='Create new account']")).click();
        System.out.println("TC2: Signup button clicked!");
    }
}

