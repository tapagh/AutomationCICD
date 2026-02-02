package SeleniumFrameworkDesign.Tests;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String productName = "ADIDAS ORIGINAL";
		
		driver.findElement(By.id("userEmail")).sendKeys("testemail12@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Password123");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		WebElement prod =  products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("ngx-spinner")));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		//Cart Page
		
		List<WebElement> productCart = driver.findElements(By.cssSelector(".cart h3"));
		Boolean cartPresent = productCart.stream().anyMatch(product->product.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(cartPresent);
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		
		Select s1 = new Select(driver.findElement(By.xpath("//select[@class='input ddl'][1]")));
		s1.selectByIndex(6);
		Select s2 = new Select(driver.findElement(By.xpath("//select[@class='input ddl'][2]")));
		s2.selectByIndex(10);		
		WebElement cvvInput = driver.findElement(with(By.tagName("input")).below(driver.findElement(By.xpath("//div[text()='CVV Code ']"))));
		cvvInput.sendKeys("244");
		WebElement name = driver.findElement(with(By.tagName("input")).below(driver.findElement(By.xpath("//div[text()='Name on Card '] "))));
		name.sendKeys("Tapabrota Ghosh");
		driver.findElement(By.cssSelector("input[placeholder*='Country']")).sendKeys("india");
		List<WebElement> countryList =  driver.findElements(By.cssSelector(".list-group span"));
		countryList.stream().filter(country->country.getText().equalsIgnoreCase("India")).forEach(s->s.click());
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1200)");
		driver.findElement(By.cssSelector(".action__submit")).click();
		String ordermsg = driver.findElement(By.className("hero-primary")).getText();
		Assert.assertTrue(ordermsg.equalsIgnoreCase("Thankyou for the order."));
	}


}
