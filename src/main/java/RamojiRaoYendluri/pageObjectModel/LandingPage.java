package RamojiRaoYendluri.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RamojiRaoYendluri.Abstractcomponents.AbstarctComponents;

public class LandingPage extends AbstarctComponents {
	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "userEmail")
	WebElement userLoginEmail;

	@FindBy(id = "userPassword")
	WebElement userLoginPassword;

	@FindBy(id = "login")
	WebElement userLogin;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorLoginmessage;
	
	public String getErrorLoginMessage()
	{  WaitForElementToAppear(errorLoginmessage);
		String error=errorLoginmessage.getText();
		return error;
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

	public ProductCataloguePage logingPage(String email, String password) {
		userLoginEmail.sendKeys(email);
		userLoginPassword.sendKeys(password);
		userLogin.click();
		return new ProductCataloguePage(driver);
	}

}
