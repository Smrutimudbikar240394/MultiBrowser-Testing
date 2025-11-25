package FlipkartPackage;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TC5_LanguageDropdownCheck extends BaseTest {

    @Test
    public void languageDropdownCheck() {
        boolean isDisplayed = driver.findElement(By.id("pageFooter")).isDisplayed();
        System.out.println("TC5: Language options section displayed? " + isDisplayed);
    }
}
