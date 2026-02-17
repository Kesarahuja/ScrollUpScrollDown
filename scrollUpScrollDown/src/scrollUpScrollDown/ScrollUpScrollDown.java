package scrollUpScrollDown;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;
public class ScrollUpScrollDown {
	 WebDriver driver;
	    String url = "https://www.easemytrip.com/";

	    @BeforeTest
	    public void setup() {

	        driver = Helper.startBrowser("Chrome");

	        driver.manage().window().maximize();
	    }

	    @Test
	    public void scrollTest() throws Exception {

	        driver.get(url);
	        Thread.sleep(5000);

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("window.scrollBy(0,1200)");
	        Thread.sleep(3000);
	        Reusability.capturedScreenShot(driver, "Scroll_Down");

	        js.executeScript("window.scrollBy(0,-1200)");
	        Thread.sleep(3000);
	        Reusability.capturedScreenShot(driver, "Scroll_Up");
	    }

	    @AfterTest
	    public void tearDown() {
	        driver.quit();
	    }
}
