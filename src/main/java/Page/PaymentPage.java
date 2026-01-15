package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage {
	WebDriver driver;
	@FindBy(xpath = "//input[@placeholder='Card Number']") WebElement cardnumber;
	@FindBy(xpath="//input[@placeholder='MM / YY']")WebElement monthyear;
	@FindBy(xpath="//input[@placeholder='CVV']")WebElement cvv;
	

	 public  PaymentPage(WebDriver driver) { 
	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	 public void Cardno( String crdno){
			cardnumber.sendKeys(crdno);
	 }
	public void Monthyear(String yr) {
		monthyear.sendKeys(yr);
	}
	public void CV(String cvno) {
		cvv.sendKeys(cvno);
	}



}



