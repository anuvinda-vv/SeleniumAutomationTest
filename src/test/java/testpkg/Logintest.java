
package testpkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Logintest extends Baseclass {

    @Test(priority = 1)
    public void login_validationmthd() throws Exception {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       
        loginobj.login_mthd("student", "Password123");
        loginobj.submit_mthd();

        wait.until(ExpectedConditions.urlContains("logged-in-successfully"));

        Assert.assertTrue(driver.getCurrentUrl().contains("logged-in-successfully"),"Login failed");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Congratulations')]")));
                

        Assert.assertTrue(loginobj.successmsg_mthd().contains("Congratulations"),"Success message not displayed");
                
       
    }
    
    @Test(priority = 2)
    public void success_mthd() throws IOException, Exception
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    	wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")));
        File screenshot = ((TakesScreenshot) driver) .getScreenshotAs(OutputType.FILE);
        FileHandler.copy(screenshot, new File("./screenshot1/successimg.png"));
               

        Thread.sleep(3000);
    }
    
    @Test(priority = 3)
    public void logout()
    {
    	loginobj.logout_mthd();
    }
    
    @Test(priority = 4)
    public void invalidlogin_mthd() throws Exception
    {
    	  
          
          loginobj.login_mthd("user","password");
          loginobj.submit_mthd();
          
          WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));
         
          File screenshot2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
          FileHandler.copy(screenshot2,new File("./screenshot2/errorimg.png"));
          
    }
}
