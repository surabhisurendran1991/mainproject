package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Regpage {
	WebDriver driver;
	@FindBy(xpath="//span[@class='wd-tools-text']")WebElement link;
	@FindBy(xpath="//a[text()='Create an Account']")WebElement create;
	@FindBy(xpath="//input[@type='text']")WebElement name;
	@FindBy(xpath="//input[@type='email']")WebElement email;
	@FindBy(xpath="//input[@type='password']")WebElement password;
	@FindBy(xpath="//button[@type='submit']")WebElement submit;
	public Regpage(WebDriver driver)
		// TODO Auto-generated constructor stub
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void Link() {
		link.click();
	}
	public void Create() {
		create.click();
	}
	public void Name(String nam) {
		name.sendKeys(nam);
	}
	public void Email(String eml) {
		email.sendKeys(eml);
	}
	public void Password(String psw) {
		password.sendKeys(psw);
	}
	public void Submit() {
		submit.click();
	}



}



