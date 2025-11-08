package scenario;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageobject.firstpage;
import resources.base;

public class test1 extends base {

	WebDriver driver;

	firstpage page1;

	@Test
	public void t1() throws InterruptedException {

		driver = intializedriver();

		driver.get("https://www.amazon.in/");

		page1 = new firstpage(driver);

		driver.manage().window().maximize();

		page1.entryfield().sendKeys("wireless mouse");

		page1.entryfield().sendKeys(Keys.ENTER);

		page1.item1().click();

		Set<String> window = driver.getWindowHandles();

		Iterator<String> itr = window.iterator();

		String parent = itr.next();

		String child = itr.next();

		driver.switchTo().window(child);

		Thread.sleep(5000);

		String text = page1.producttitle().getText();

	//	System.out.println(text);

		page1.add().click();

		page1.gotocart().click();

		page1.increse().click();
		
		Thread.sleep(5000);

		String text23 = page1.amount().getText();

		System.out.println(text23);

	}

}
