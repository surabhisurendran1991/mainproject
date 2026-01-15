package Page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	@FindBy(xpath="//span[text()='LED TV']") WebElement search;
	@FindBy(xpath="//a[@role='button']")WebElement add;
	@FindBy(xpath="//a[text()='Checkout']")WebElement checkout;
	 public  HomePage(WebDriver driver) { 
			
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
		 public void Search(){
				search.click();
		 }
		public void Add(){
			add.click();
		}
		public void Checkout() {
			checkout.click();
		}
		
	

}



