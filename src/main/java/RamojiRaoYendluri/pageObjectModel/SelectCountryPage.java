package RamojiRaoYendluri.pageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import RamojiRaoYendluri.Abstractcomponents.AbstarctComponents;

public class SelectCountryPage extends AbstarctComponents {
	WebDriver driver;

	public SelectCountryPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[placeholder*='Select']")
	WebElement selectCountryBox;
	@FindBy(css = ".ta-results button:last-of-type")
	WebElement selectIndia;
	@FindBy(css = ".actions a")
	WebElement submitOnSelectCountryPage;

	public ThankyouPage SelectingCountryIndia(String countryName) {
		Actions a = new Actions(driver);
		WaitForElementToAppear(selectCountryBox);
		a.sendKeys(selectCountryBox, countryName).build().perform();
		selectIndia.click();
		submitOnSelectCountryPage.click();
		return new ThankyouPage(driver);
	}

}
