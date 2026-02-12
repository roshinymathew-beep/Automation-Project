package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	
	WebDriver driver;
	@FindBy(xpath="/html/body/div[4]/header/div[1]/div[2]/div[3]/div[1]/div/ul/li[2]/a")
    WebElement myAccount;
	@FindBy(xpath="//*[@id=\"content-top\"]/div/div/div/div/div/div/div/a")
	WebElement logout;
	@FindBy(xpath="//*[@id=\"content\"]/div/div/a")
	WebElement confirmLogout;
	 public LogoutPage(WebDriver driver)
	    {
	        this.driver=driver;
	        PageFactory.initElements(driver, this);
	    }
	public void logout()
	{
		myAccount.click();
        logout.click();
        confirmLogout.click();
	}
	
}
