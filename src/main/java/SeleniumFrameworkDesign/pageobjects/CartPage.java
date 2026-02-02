package SeleniumFrameworkDesign.pageobjects;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".cart h3")
	List<WebElement> productCart;
	
	@FindBy(xpath="//button[text()='Checkout']")
	WebElement checkoutBtn;
	

	public boolean verifyProductInCart(String productName)
	
	{
		Boolean match = productCart.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		return match;
	}
	
	public CheckOutPage gotoCheckOutPage()
	{
		checkoutBtn.click();
		return new CheckOutPage(driver);
	}

}
