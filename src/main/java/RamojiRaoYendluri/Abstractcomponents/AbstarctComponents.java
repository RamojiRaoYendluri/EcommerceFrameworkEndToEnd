package RamojiRaoYendluri.Abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RamojiRaoYendluri.pageObjectModel.CartPage;
import RamojiRaoYendluri.pageObjectModel.OrdersPage;

public class AbstarctComponents {

	WebDriver driver;

	public AbstarctComponents(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	By toastContainer = By.id("toast-container");
	By spinner = By.cssSelector(".col-lg-4");
	@FindBy(css="[routerlink*='myorders']")
	WebElement myOrderBox;
	@FindBy(css = "[routerlink*='cart']")
	WebElement CartButtonOnTop;
	

	@FindBy(xpath="(//button[contains(@routerlink,'dashboard')])[2]")
	WebElement OrderHistoryBox;

	public void WaitForElementToAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated((findBy)));
	}

	public void WaitForElementToDisappear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOfElementLocated((findBy)));

	}

	public void WaitForElementToDisappear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void WaitForElementToAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	
	/*
	 * public CartPage goToCartPage() { CartButtonOnTop.click(); return new
	 * CartPage(driver);
	 * 
	 * }
	 */
	public OrdersPage goToOrdersPage() {
		OrderHistoryBox.click();
		return new OrdersPage(driver);

	}

}
