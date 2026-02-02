package SeleniumFrameworkDesign.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumFrameworkDesign.TestComponents.BaseTest;
import SeleniumFrameworkDesign.pageobjects.CartPage;
import SeleniumFrameworkDesign.pageobjects.CheckOutPage;
import SeleniumFrameworkDesign.pageobjects.OrderHistryPage;
import SeleniumFrameworkDesign.pageobjects.OrderPage;
import SeleniumFrameworkDesign.pageobjects.ProductCatalogue;

public class SubmitOrder extends BaseTest {

	String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider="getData", groups="purchase")
	//public void submitOrder(String email, String password, String product) throws IOException, InterruptedException 
	public void submitOrder(HashMap<String, String> data) throws IOException, InterruptedException 
	{

		// Landing Page
		ProductCatalogue productCatalogue = landingPage.loginApplication(data.get("email"),data.get("password"));
		productCatalogue.addToCart(data.get("product"));
		CartPage cartPage = productCatalogue.gotoCartPage();

		// Cart Page
		Boolean match = cartPage.verifyProductInCart(data.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.gotoCheckOutPage();

		// Checkout page
		String countryName = "India";
		checkOutPage.selectCountryName(countryName);
		OrderPage orderPage = checkOutPage.submitOrder();

		// PaceOrder Page
		String confirmationmsg = orderPage.getConfirmationmsg();
		Assert.assertTrue(confirmationmsg.equalsIgnoreCase("Thankyou for the order."));
	}

	@Test(dependsOnMethods = "submitOrder")
	public void orderHistryTest() {

		ProductCatalogue productCatalogue = landingPage.loginApplication("testemail12@gmail.com", "Password123");
		OrderHistryPage orderHistryPage = productCatalogue.gotoOrderHistryPage();
		Assert.assertTrue(orderHistryPage.verifyProduct(productName));
	}
	

	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String, String>> data = getDataReaderToMap(System.getProperty("user.dir")+"//src//test//java/SeleniumFrameworkDesign//Data//PurchaseOrder.json");
		
		return new Object[][] { {data.get(0)},{data.get(1)} };
	}
	
//	
//	@DataProvider
//	public Object[][] getData() {
//		
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "testemail12@gmail.com");
//		map.put("password", "Password123");
//		map.put("product", "ADIDAS ORIGINAL");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "testemail13@gmail.com");
//		map1.put("password", "Password123");
//		map1.put("product", "ADIDAS ORIGINAL");
//		
//		
//		return new Object[][] { {map},{map1} };
//	}
	
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] { { "testemail12@gmail.com", "Password123", "ADIDAS ORIGINAL" },
//				{ "testemail13@gmail.com", "Password123", "ADIDAS ORIGINAL" } };
//	}

}
