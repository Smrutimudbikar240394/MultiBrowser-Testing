package FlipkartPackage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

	public class BaseTest {

	    public WebDriver driver;
	    String browser = System.getProperty("browser", "chrome"); // default = chrome

	   // @Parameters("browser")
	    @BeforeClass
	    //public void setup(String browser) 
	    public void setup()
	    {

	        if(browser.equalsIgnoreCase("chrome")) 
	        {
	            driver = new ChromeDriver();
	        } 
	        else if(browser.equalsIgnoreCase("firefox")) 
	        {
	            driver = new FirefoxDriver();
	        } 
	        else if(browser.equalsIgnoreCase("edge")) 
	        {
	            driver = new EdgeDriver();
	        } 
	        else 
	        {
	            throw new IllegalArgumentException("Invalid browser: " + browser);
	        }

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.facebook.com/");
	    }

	    @AfterClass
	    public void tearDown() {
	        driver.quit();
	    }
	}



