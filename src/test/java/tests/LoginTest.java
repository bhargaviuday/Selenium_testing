package tests;

import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest extends BaseTest {
	
	@Test
	public void testLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		ProductsPage productsPage = new ProductsPage(driver);
		productsPage.logout();
	
		
}
}
