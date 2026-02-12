package PagePkg;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage {
	 WebDriver driver;
	 @FindBy(xpath="//*[@id=\"search\"]/div/div/span/input[2]")
	 WebElement search;
	 @FindBy(xpath="//*[@id=\"search\"]/div/div/button")
	 WebElement searchbtn;
	 @FindBy(xpath="//*[@id=\"content\"]/div[3]/div[2]/div[6]/div/div[1]/a/div")
	 WebElement AlmondWhiteChoc;
	 @FindBy(xpath="//*[@id=\"content\"]/div[3]/div[2]/div[6]/div/div[2]/div[5]/div/div[1]/a/span")
	 WebElement addToCart;
	
	 public SearchPage(WebDriver driver)
	    {
	        this.driver=driver;
	        PageFactory.initElements(driver, this);
	    }
	public void cakeAdd() throws InterruptedException 
    {
        search.sendKeys("Chocolate");
        searchbtn.click();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,1000)");
        Actions act=new Actions(driver);
        act.moveToElement(AlmondWhiteChoc).perform();
        addToCart.click();
        
        
    }
   


}
