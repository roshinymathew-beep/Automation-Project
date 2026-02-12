package PagePkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AccountPage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"search\"]/div/div/span/input[2]")
    WebElement search;
    @FindBy(xpath="//*[@id=\"search\"]/div/div/button")
    WebElement searchbtn;
    @FindBy(xpath="/html/body/div[4]/ul/li[1]/a/i")   
    WebElement home;
    public AccountPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
    public void successLogin() throws InterruptedException
    {
        titleVerification();
    }

    public void titleVerification() throws InterruptedException
    {
        String actTitle=driver.getTitle();
        String expTitle="My Account";
        Assert.assertEquals(expTitle, actTitle);
        home.click();
        //aboutUs();
        
    }

}
