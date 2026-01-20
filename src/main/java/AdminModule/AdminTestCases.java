package AdminModule;
import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.FileUtility.ReadFromExcel;
import com.crm.javaUtility.GenerateDynamicData;
import com.crm.pom.AdminPom;
import com.crm.pom.DashBoradPom;
import com.crm.pom.homePage;



public class AdminTestCases extends HomePageBase {
	

    @Test
    public void TC_0001() throws EncryptedDocumentException, IOException, InterruptedException {

        homePage home = new homePage(driver);
        home.admin().click();

        AdminPom ad = new AdminPom(driver);
        ad.add().click();

        Actions act = new Actions(driver);
        act.click(ad.employee_user_rolename()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();

        act.click(ad.status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
        String password=ReadFromExcel.single("Sheet1", 1, 2);
        ad.password().sendKeys(password);
        String empName=ReadFromExcel.single("Sheet1", 1, 3);
        ad.employee_name().sendKeys(empName);
        Thread.sleep(2000);
        act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
        String username=GenerateDynamicData.dynamicName(ReadFromExcel.single("Sheet1",1, 4));
        System.out.println(username);
        ad.username().sendKeys(username);
        ad.confirmpassword().sendKeys(password);
        ad.save().click();
        List<WebElement> adminUser=driver.findElements(By.xpath("//div[text()='"+username+"']"));
        assertTrue(adminUser.size()>0,"Admin is Not Created");
        Reporter.log("Admin is Created Successfully...",true);
        
   }
    @Test
    public void TC_063() {
    	
    	
    	homePage home = new homePage(driver);
        home.dashboard().click();
        DashBoradPom dash=new DashBoradPom(driver);
        dash.AssignLeaveIcon().click();
        
    	
    }
    
    
    
    public void TC_003() {
    	
    }
    
    
}
