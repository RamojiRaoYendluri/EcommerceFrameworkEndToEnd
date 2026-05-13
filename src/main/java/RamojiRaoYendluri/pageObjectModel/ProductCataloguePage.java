package RamojiRaoYendluri.pageObjectModel;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RamojiRaoYendluri.Abstractcomponents.AbstarctComponents;

public class ProductCataloguePage extends AbstarctComponents {
	WebDriver driver;

	public ProductCataloguePage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	By toast = By.id("toast-container");
	By ProductBoxes = By.cssSelector(".col-lg-4");
	@FindBy(css = ".col-lg-4")
	List<WebElement> products;
	By addToCartButton = By.cssSelector(".card-body button:last-of-type");
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	@FindBy(css = "[routerlink*='cart']")
	WebElement CartButtonOnTop;
	
	@FindBy(css = "tr td:nth-child(3)")
	WebElement nameinOrderHistoryPage;


	public List<WebElement> getproductsIntoList() {
		WaitForElementToDisappear(toast);
		WaitForElementToAppear(ProductBoxes);
		return products;
	}

	public WebElement filterProducts(String ProductName) {
		WebElement prod = getproductsIntoList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst()
				.orElse(null);
		return prod;
	}

	public void clickingaddToCartButtonUnderItem(String ProductName) throws InterruptedException {
		WebElement prod = filterProducts(ProductName);
		prod.findElement(addToCartButton).click();
		WaitForElementToAppear(toast);
		Thread.sleep(1000);
	    //WaitForElementToDisappear(spinner);
	}

	public CartPage goToCartPage() {
		CartButtonOnTop.click();
		return new CartPage(driver);

	}
	

	

}
