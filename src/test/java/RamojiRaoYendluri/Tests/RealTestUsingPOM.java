package RamojiRaoYendluri.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RamojiRaoYendluri.TestComponents.BaseTest;
import RamojiRaoYendluri.TestData.bringData;
import RamojiRaoYendluri.pageObjectModel.CartPage;
import RamojiRaoYendluri.pageObjectModel.LandingPage;
import RamojiRaoYendluri.pageObjectModel.OrdersPage;
import RamojiRaoYendluri.pageObjectModel.ProductCataloguePage;
import RamojiRaoYendluri.pageObjectModel.SelectCountryPage;
import RamojiRaoYendluri.pageObjectModel.ThankyouPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RealTestUsingPOM extends BaseTest{

	String ProductName;
	public ProductCataloguePage productCatalogue ;
	@Test(dataProvider="getData",groups={"dataDriventest"})
	public void TotalRealTestnotErrorvalidation(HashMap<String,String> input) throws IOException, InterruptedException {
		/*
		 * productCatalogue
		 * =landingPage.logingPage(input.get("email"),input.get("password"));
		 * productCatalogue.getproductsIntoList();
		 * productCatalogue.filterProducts(input.get("product"));
		 * productCatalogue.clickingaddToCartButtonUnderItem(ProductName); CartPage
		 * cartPage =productCatalogue.goToCartPage(); boolean match
		 * =cartPage.getCartItemsList(ProductName); Assert.assertTrue(match);
		 * SelectCountryPage selectCountryPage=cartPage.goToSelectCountryPage();
		 * ThankyouPage thankyou=selectCountryPage.SelectingCountryIndia("india");
		 * String thankYouMessage=thankyou.thankyouforOrder();
		 * Assert.assertEquals(thankYouMessage, "THANKYOU FOR THE ORDER.");
		 */
		  ProductName = input.get("ProductName");

		    productCatalogue =
		    landingPage.logingPage(input.get("email"),
		    input.get("password"));

		    productCatalogue.getproductsIntoList();

		    productCatalogue.clickingaddToCartButtonUnderItem(ProductName);

		    CartPage cartPage = productCatalogue.goToCartPage();

		    boolean match =
		    cartPage.getCartItemsList(ProductName);

		    Assert.assertTrue(match);

		    SelectCountryPage selectCountryPage =
		    cartPage.goToSelectCountryPage();

		    ThankyouPage thankyou =
		    selectCountryPage.SelectingCountryIndia("india");

		    String thankYouMessage =
		    thankyou.thankyouforOrder();

		    Assert.assertEquals(thankYouMessage,
		    "THANKYOU FOR THE ORDER.");
	}
	
	@Test(dependsOnMethods= {"TotalRealTestnotErrorvalidation"},groups= {"hello"})
	public void orderHistoryCheck()
	{
		String ProductName="ZARA COAT 3";
		productCatalogue =landingPage.logingPage("ramojiraoyendluri983@gmail.com", "Ramojirao@983");
		OrdersPage ordersPage=productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(ProductName));
		
	}
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
	
		bringData jsonData= new bringData();
		List<HashMap<String,String>> data=jsonData.getJsonData(System.getProperty("user.dir") + "//src//test//java//RamojiRaoYendluri//TestData//Data.json");
		
		return new Object[][]{{data.get(0)},{data.get(1)}};
	}
	
	

	
}
