package Page;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {
	WebDriver driver;
	@FindBy(xpath = "//span[@class='wd-tools-text']") WebElement loglink;
	@FindBy(xpath="//input[@id='username']")WebElement username;
	@FindBy(xpath="//input[@id='password']")WebElement logpassword;
	@FindBy(xpath = "//button[text()='Log in']")WebElement login;

	 public  Login(WebDriver driver) { 
	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 public void loginlink(){
			loglink.click();
	 }
	public void Username(String unam) {
		username.sendKeys(unam);
	}
	public void Lpassword(String pass) {
		logpassword.sendKeys(pass);
	}
	public void button(){
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(login));
	login.click();
	}
	
	}
	






