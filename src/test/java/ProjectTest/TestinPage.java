package ProjectTest;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v140.log.Log;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Base.BasePage;
import Page.CheckoutPage;
import Page.PaymentPage;
import Page.Regpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestinPage extends BasePage{
WebDriver driver;

		
@org.testng.annotations.Test(priority = 0)
		
		public void test() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			Regpage page1=new Regpage(driver);
			page1.Link();
			page1.Create();
			page1.Name("surabhi");
			page1.Email("surabhi@gmail.com");
			page1.Password("abc");
			page1.Submit();
		}
		@org.testng.annotations.Test(priority = 1)
		public void test1() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Page.Login page2=new Page.Login(driver);
			page2.loginlink();
			page2.Username("surabhi");
			page2.Lpassword("abc");
			page2.button();
			
		}
		@org.testng.annotations.Test(priority = 2)
		public void test2() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			Page.HomePage page3=new Page.HomePage(driver);
			page3.Search();
			page3.Add();
			page3.Checkout();
			
			
		}
		@org.testng.annotations.Test(priority = 3)
		public void test3() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			CheckoutPage page4=new CheckoutPage(driver);
			page4.Firstname("surabhi");
			page4.Lastname("surendran");
			page4.Address("abc123");
			page4.City("ktm");
			page4.Pincode("686532");
			page4.Email("surabhi@gmail.com");
			page4.Term();
			page4.Button();
			
			
		}
		
		@org.testng.annotations.Test(priority = 4)
		public void test4() {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			PaymentPage page5=new PaymentPage(driver);
			page5.Cardno("12345");
			page5.Monthyear("1991");
			page5.CV("120");
			
		


}}
