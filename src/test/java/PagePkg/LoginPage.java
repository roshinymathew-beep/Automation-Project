package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"input-email\"]")
    WebElement uname;
    @FindBy(xpath="//*[@id=\"input-password\"]")
    WebElement pwd;
    @FindBy(xpath = "//*[@id=\"content\"]/div/div[2]/div/form/div[3]/div/button")
    WebElement loginBtn;
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
    public void setValues(String userName,String password)
    {
        
        uname.clear();
        pwd.clear();
        uname.sendKeys(userName);
        pwd.sendKeys(password); 
    }
    
    public void clickLoginBtn()
    {
        loginBtn.click();
    }

}
