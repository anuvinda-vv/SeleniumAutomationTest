package pagepkg;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {

	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"username\"]")WebElement username;
	@FindBy(xpath = "//*[@id=\"password\"]")WebElement password;
	@FindBy(xpath = "//*[@id=\"submit\"]")WebElement submit;
	@FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/div/div/div/a")WebElement logout;
	@FindBy(xpath = "//*[@id=\"loop-container\"]/div/article/div[2]/p[1]/strong")WebElement successmsg;
	
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void login_mthd(String un,String pass)
	{
		username.sendKeys(un);
		password.sendKeys(pass);

	}
	
	public void submit_mthd()
	{
		submit.click();
	}

	
	
	public void logout_mthd() {

        logout.click();
    }

	public  String successmsg_mthd() {
		successmsg.getText();
		return null;
	}
}
