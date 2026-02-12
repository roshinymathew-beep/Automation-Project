package PagePkg;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CakePage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"input-option744\"]")
    WebElement weight;
    @FindBy(xpath="//*[@id=\"product\"]/div[4]/div[2]/div/span/button/i")
    WebElement date;
    @FindBy(xpath="/html/body/div[6]/div/div[1]/table/thead/tr[1]/th[2]")
    WebElement month;
    @FindBy(xpath="/html/body/div[6]/div/div[1]/table/thead/tr[1]/th[3]")
    WebElement nextBtn;
    @FindBy(xpath="/html/body/div[6]/div/div[1]/table/tbody/tr/td")
    List<WebElement> dates;
    @FindBy(xpath="//*[@id=\"input-option746\"]")
    WebElement msg;
    @FindBy(xpath="//*[@id=\"input-option747\"]")
    WebElement timeslot;
    @FindBy(xpath="//*[@id=\"button-cart\"]")
    WebElement addCartBtn;
    public CakePage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver, this);
    }
	public void cakeDetails()
	{
		//Thread.sleep(3000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,500)");
        Select wt=new Select(weight);
        wt.selectByIndex(1);
        date.click();
        datePickMethod("February 2026","16");
        msg.sendKeys("Happy Birthday");
        Select time=new Select(timeslot);
        time.selectByVisibleText("6 PM - 9 PM");
        js.executeScript("window.scrollBy(0,100)");
        addCartBtn.click();   
	}
	 private void datePickMethod(String expMonth, String expdate)
	    {
	        while(true)
	        {
	             String actMonth=month.getText();
	                                                        
	            //System.out.println(month);
	            //break;
	            if(actMonth.equals(expMonth))
	            {
	                break;
	            }
	            else
	            {
	                nextBtn.click();
	            }
	        }
	        
	        for(WebElement d:dates)
	        {
	            String datetext=d.getText();
	            if(datetext.equals(expdate))
	            {
	                d.click();
	                break;
	            }
	        }
	    }

}
