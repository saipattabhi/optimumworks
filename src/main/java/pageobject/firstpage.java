package pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class firstpage {

	WebDriver driver;

	public firstpage(WebDriver driver) {

		this.driver = driver;

		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//*[@id=\"twotabsearchtextbox\"]")

	public WebElement entryfield;

	@FindBy(xpath = "//*[contains(text(),\"Amkette Hush Pro Epic M Rechargeable Wireless Mouse/Bluetooth Mouse | 3 Device Connectivity (2xBT&2.4G) with Top Mounted Device Switch Button, Silent Switches, Ergonomic Design, Upto 3200 DPI (White)\")]")

	public WebElement item1;

	@FindBy(xpath = "//*[@id=\"titleSection\"]")

	public WebElement producttitle;

	@FindBy(xpath = "//*[@href=\"/cart?ref_=sw_gtc\"]")

	public WebElement gotocart;

	@FindBy(css = "input#add-to-cart-button")

	public WebElement add;
	
	@FindBy(xpath="//*[@aria-label=\"Increase quantity by one\"]")
	
	public WebElement increse;
	
	
	@FindBy(xpath="//*[@id=\"sc-subtotal-amount-buybox\"]//span[text()=\"₹1,398.00\"]")
	
	public WebElement amount;

	public WebElement entryfield() {

		return entryfield;
	}

	public WebElement item1() {
		return item1;
	}

	public WebElement producttitle() {

		return producttitle;
	}

	public WebElement add() {
		return add;
	}

	public WebElement gotocart() {

		return gotocart;
	}
	
	public WebElement increse()
	{
		
		return increse;
	}
	
	public WebElement amount()
	{
		return amount;
	}
	

}
