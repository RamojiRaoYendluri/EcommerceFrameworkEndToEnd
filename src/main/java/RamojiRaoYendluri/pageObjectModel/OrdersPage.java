package RamojiRaoYendluri.pageObjectModel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RamojiRaoYendluri.Abstractcomponents.AbstarctComponents;

public class OrdersPage extends AbstarctComponents {
	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "tr td:nth-child(3)")
	List<WebElement> OrderProducts;
	@FindBy(xpath = "(//button[@type='button'])[2]")
	WebElement proceedButtonOnCartPage;

	public boolean verifyOrderDisplay(String ProductName) {
		boolean match = OrderProducts.stream().anyMatch(OrderProduct -> OrderProduct.getText().equals(ProductName));
		return match;
	}
}




