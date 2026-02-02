package SeleniumFrameworkDesign.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumFrameworkDesign.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);//This line is written by default, not required to be written
	}
	
	By productListBy = By.cssSelector(".mb-3");
	By productBy = By.cssSelector(".card-body button:last-of-type");
	By toastcontainerBy = By.id("toast-container");
	By spinnerBy = By.cssSelector("ngx-spinner");
	
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	
	public List<WebElement> getProductList()
	{
		waitForElementVisible(productListBy);
		return products;
	}
	
	public void addToCart(String productName) throws InterruptedException
	{
		WebElement prod = getProductByName(productName);
		prod.findElement(productBy).click();
		waitForElementVisible(toastcontainerBy);
		waitForElementInvisible(spinnerBy);
	}
	
	public WebElement getProductByName(String productName)
	{
		WebElement prod =  products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
}
