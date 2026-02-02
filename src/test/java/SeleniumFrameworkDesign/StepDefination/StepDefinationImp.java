package SeleniumFrameworkDesign.StepDefination;

import java.io.IOException;

import org.testng.Assert;

import SeleniumFrameworkDesign.TestComponents.BaseTest;
import SeleniumFrameworkDesign.pageobjects.CartPage;
import SeleniumFrameworkDesign.pageobjects.CheckOutPage;
import SeleniumFrameworkDesign.pageobjects.LandingPage;
import SeleniumFrameworkDesign.pageobjects.OrderPage;
import SeleniumFrameworkDesign.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinationImp extends BaseTest {

	LandingPage landingPage;
	ProductCatalogue productCatalogue;
	CartPage cartPage;
	CheckOutPage checkOutPage;
	OrderPage orderPage;

	@Given("I land the ecomerce website")
	public void I_land_the_ecomerce_website() throws IOException {
		landingPage = launchApplication();
	}

	@Given("^login with (.+) and (.+)$")
	public void login_with_valid_username_and_password(String userName, String password) {
		productCatalogue = landingPage.loginApplication(userName, password);
	}

	@When("^i add (.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {

		productCatalogue.addToCart(productName);

	}

	@And("^checkout (.+) and submit the order$")
	public void checkout_and_submit_order(String productName) throws InterruptedException {
		cartPage = productCatalogue.gotoCartPage();
		Boolean match = cartPage.verifyProductInCart(productName);
		Assert.assertTrue(match);
		checkOutPage = cartPage.gotoCheckOutPage();
		String countryName = "India";
		checkOutPage.selectCountryName(countryName);
		orderPage = checkOutPage.submitOrder();
	}

	@Then("{string} is displayed on confirmation page")
	public void confirmation_message_is_displayed_on_confirmation_page(String string) {
		String confirmationmsg = orderPage.getConfirmationmsg();
		Assert.assertTrue(confirmationmsg.equalsIgnoreCase(string));
		driver.close();
	}

	@Then("{string} is displayed landing page")
	public void error_message_displayed(String string) {
		Assert.assertEquals(landingPage.getErrorMessage(), "Incorrect email or password.");
		driver.close();
	}
}
