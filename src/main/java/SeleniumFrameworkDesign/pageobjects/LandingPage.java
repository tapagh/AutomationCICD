package SeleniumFrameworkDesign.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameworkDesign.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);// This line is written by default, not required to be written
	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement passwordinput;

	@FindBy(id = "login")
	WebElement loginbtn;
	
	@FindBy(id = "toast-container")
	WebElement errorMsg;

	public ProductCatalogue loginApplication(String userName, String password) {
		userEmail.sendKeys(userName);
		passwordinput.sendKeys(password);
		loginbtn.click();
		return new ProductCatalogue(driver);
	}

	public void goTo(String url) {
		driver.get(url);
	}

	public String getErrorMessage() {
		
		waitForElementVisible(errorMsg);
		return errorMsg.getText();
	}
}
