package TestPkg;

import org.testng.annotations.Test;

import BasePkg.BaseClass;
import PagePkg.AccountPage;
import PagePkg.CakePage;
import PagePkg.HomePage;
import PagePkg.LoginPage;
import PagePkg.LogoutPage;
import PagePkg.SearchPage;
import UtilityPkg.UtilClass;

public class TestClass extends BaseClass {
	@Test
    public void testMethod() throws InterruptedException
    {
    HomePage home=new HomePage(driver);
    LoginPage login=new LoginPage(driver);
    AccountPage account=new AccountPage(driver);
    SearchPage search=new SearchPage(driver);
    CakePage cake=new CakePage(driver);
    LogoutPage out=new LogoutPage(driver);
    
    
    
    home.logoVerification();
    //home.brokenLinks();
    
    home.login();
    String xlPath="D:\\SW Testing\\ExcelDataDriven\\cakehut_data.xlsx";
    String sheetName="Sheet1";
    int rowCount=UtilClass.getRowCount(xlPath, sheetName);
    for(int i=1;i<=rowCount;i++)
    {
        String userName=UtilClass.getCellValue(xlPath, sheetName, i, 0);
        String password =UtilClass.getCellValue(xlPath, sheetName, i, 1);
        login.setValues(userName, password);
        login.clickLoginBtn();
        
    }
    
    account.successLogin();
    search.cakeAdd();
    cake.cakeDetails();
    out.logout();
    

    }


}
