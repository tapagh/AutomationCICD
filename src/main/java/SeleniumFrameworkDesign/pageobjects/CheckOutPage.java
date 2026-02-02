package SeleniumFrameworkDesign.pageobjects;


import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOutPage {
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//select[@class='input ddl'][1]")
	WebElement dateElement;
	
	@FindBy(xpath="//select[@class='input ddl'][2]")
	WebElement monthElement;
	
	@FindBy(xpath="//div[text()='CVV Code ']")
	WebElement cvvLabelElement;
	
	@FindBy(xpath="//div[text()='Name on Card '] ")
	WebElement nameLabelElement;
	
	@FindBy(css="input[placeholder*='Country']")
	WebElement countryInput;
	
	@FindBy(css=".list-group span")
	List<WebElement> countryList;
	
	@FindBy(css=".action__submit")
	WebElement placeOredrbtn;
	
	By inputTagName = By.tagName("input");
	
	public void selectCountryName(String countryName) throws InterruptedException
	{
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1200)");
		countryInput.sendKeys(countryName);
		countryList.stream().filter(country->country.getText().equalsIgnoreCase(countryName)).forEach(s->s.click());
	}
	
	public OrderPage submitOrder()
	{
		placeOredrbtn.click();
		return new OrderPage(driver);
	}

}
