package RamojiRaoYendluri.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import RamojiRaoYendluri.TestComponents.BaseTest;
import RamojiRaoYendluri.TestComponents.Retry;
import RamojiRaoYendluri.pageObjectModel.CartPage;
import RamojiRaoYendluri.pageObjectModel.LandingPage;
import RamojiRaoYendluri.pageObjectModel.ProductCataloguePage;
import RamojiRaoYendluri.pageObjectModel.SelectCountryPage;
import RamojiRaoYendluri.pageObjectModel.ThankyouPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ErrorValidations extends BaseTest{

	@Test(groups="LoginpageErrorValidation",retryAnalyzer=Retry.class)
	public void LoginPageErrors() throws IOException {

		landingPage.logingPage("ramojiraoyendlu983@gmail.com", "Ramojirao@983");
		Assert.assertEquals(landingPage.getErrorLoginMessage(),"Incorrect email or password.");
	}
	
	@Test
	
	public void productPageError() throws InterruptedException
	{
		String ProductName = "ZARA COAT 3";
		ProductCataloguePage productCatalogue =landingPage.logingPage("ramojiraoyendluri983@gmail.com", "Ramojirao@983");
		productCatalogue.getproductsIntoList();
		productCatalogue.filterProducts(ProductName);
		productCatalogue.clickingaddToCartButtonUnderItem(ProductName);
		CartPage cartPage =productCatalogue.goToCartPage();
		boolean match =cartPage.getCartItemsList(ProductName);
		Assert.assertTrue(match);

	}

}
