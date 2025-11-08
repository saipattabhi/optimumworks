package resources;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class base {

public	WebDriver driver;

	public WebDriver intializedriver() {

		WebDriverManager.chromedriver().setup();

		driver = new ChromeDriver();
		
		return driver;

	}

}
