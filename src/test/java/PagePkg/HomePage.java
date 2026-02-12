package PagePkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
    int count=0;
	@FindBy(xpath="//*[@id=\"logo\"]/a/img")
    WebElement logo;
    @FindBy(tagName="a")
    List<WebElement> li;
    @FindBy(xpath="/html/body/div[4]/header/div[1]/div[2]/div[3]/div[1]/div/ul/li[2]/a")
    WebElement myAccount;
    public HomePage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
    public void logoVerification()
    {
        if(logo.isDisplayed())
            System.out.println("Logo displayed");
        else 
            System.out.println("Logo not displayed");
    }
    public void brokenLinks()
    {
        for(WebElement linkdtls:li)
        {
            String link=linkdtls.getAttribute("href");
            verifyLink(link);
            //System.out.println(count);
        }
        
        System.out.println("No. of broken links : "+count);
    }
    private void verifyLink(String link) {
        try
        {   
        URI obj=new URI(link);
        HttpURLConnection con=(HttpURLConnection)obj.toURL().openConnection();
        int responseCode=con.getResponseCode();
        
        if(responseCode==404)
        {
            count++;
            System.out.println(link+"------->Broken link");
        }
    
        }
        catch(Exception e)
        {
        System.out.println(e.getMessage());
        }
        
        }
    public void login()
    {
    	myAccount.click();
    }

}
