import org.openqa.selenium.By;
import org.openqa.selenium.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import org.testng.annotations.Test;

public class Saucedemo {
	
	WebDriver driver;
	@BeforeTest
	public void setup() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}
	@Test(groups = {"smoke"})
	public void step1() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	@Test
	public void step2() {
		driver.findElement(By.xpath("//div[text()='Test.allTheThings() T-Shirt (Red)']"));
		driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)")).click();
		driver.findElement(By.xpath("//div[@id=\"shopping_cart_container\"]/a")).click();
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		
		driver.findElement(By.id("first-name")).sendKeys("Krithika");
		driver.findElement(By.id("last-name")).sendKeys("Uday");
		driver.findElement(By.id("postal-code")).sendKeys("123456");
		
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("finish")).click();
		
		WebElement message = driver.findElement(By.tagName("h2"));
		System.out.println("Order Status :" +message.getText());
		
		driver.quit();
	}
	}

