package RamojiRaoYendluri.pageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RamojiRaoYendluri.Abstractcomponents.AbstarctComponents;

public class CartPage extends AbstarctComponents {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> CartProducts;
	@FindBy(xpath = "(//button[@type='button'])[2]")
	WebElement proceedButtonOnCartPage;
	

	public boolean getCartItemsList(String ProductName) throws InterruptedException {
		Thread.sleep(5000);
		boolean match = CartProducts.stream().anyMatch(CartProduct -> CartProduct.getText().equals(ProductName));
		return match;
	}

	public SelectCountryPage goToSelectCountryPage() {
		proceedButtonOnCartPage.click();
		return new SelectCountryPage(driver);
	}

}
