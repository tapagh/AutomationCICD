package SeleniumFrameworkDesign.Tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import SeleniumFrameworkDesign.TestComponents.BaseTest;
import SeleniumFrameworkDesign.pageobjects.CartPage;
import SeleniumFrameworkDesign.pageobjects.ProductCatalogue;
import SeleniumFrameworkDesign.TestComponents.Retry;


public class ErrorValidation extends BaseTest {

	@Test(groups = { "ErrorHandeling" }, retryAnalyzer = Retry.class)
	public void login() throws IOException, InterruptedException {

		landingPage.loginApplication("tetemail12@gmail.com", "Password123");
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
	}

	@Test
	public void productVerify() throws IOException, InterruptedException {

		String productName = "ADIDAS ORIGINAL";

		// Landing Page
		ProductCatalogue productCatalogue = landingPage.loginApplication("testemail12@gmail.com", "Password123");
		productCatalogue.addToCart(productName);
		CartPage cartPage = productCatalogue.gotoCartPage();

		// Cart Page
		Boolean match = cartPage.verifyProductInCart(productName);
		Assert.assertTrue(match);
	}

}
