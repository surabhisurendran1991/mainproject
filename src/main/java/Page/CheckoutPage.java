package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage {
	WebDriver driver;
	@FindBy(xpath = "//input[@name='billing_first_name']") WebElement firstname;
	@FindBy(xpath="//input[@name='billing_last_name']")WebElement lastname;
	@FindBy(xpath="//input[@name='billing_address_1']")WebElement address;
	@FindBy(xpath = "//input[@name='billing_city']")WebElement  city;
	@FindBy(xpath = "//span[text()='Kerala']")WebElement  state;
	@FindBy(xpath = "//input[@name='billing_postcode']")WebElement  pincode;
	@FindBy(xpath = "//input[@name='billing_phone']")WebElement phone ;
	@FindBy(xpath = "//input[@name='billing_email']")WebElement  email;
	@FindBy(xpath = "//input[@id='terms']")WebElement term;
	@FindBy(xpath = "//button[text()='Place order']")WebElement button;

	  public CheckoutPage(WebDriver driver) {
		// TODO Auto-generated constructor stu(WebDriver driver) { 
	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 
	public void Firstname(String fnam) {
		firstname.sendKeys(fnam);
	}
	public void Lastname(String lnam) {
		lastname.sendKeys(lnam);
	}
	public void Address(String adrs) {
		address.sendKeys(adrs);
	}
	public void City(String cty) {
		city.sendKeys(cty);
	}
	public void State() {
		Select State =new Select(state);
		State.selectByIndex(1);
		
	}
	public void Pincode(String pin) {
		pincode.sendKeys(pin);
	}
	public void Phone(String ph) {
		phone.sendKeys(ph);
	}
	public void Email(String eml) {
		email.sendKeys(eml);
	}
	public void Term(){
		term.click();
	}
	public void Button() {
		button.click();;
	}
	


}



