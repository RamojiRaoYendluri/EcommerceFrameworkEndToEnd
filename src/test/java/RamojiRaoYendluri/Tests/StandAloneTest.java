package RamojiRaoYendluri.Tests;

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

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		
		String ProductName ="ZARA COAT 3";
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
        driver.findElement(By.id("userEmail")).sendKeys("ramojiraoyendluri983@gmail.com");  //LandingPage
        driver.findElement(By.id("userPassword")).sendKeys("Ramojirao@983");
        driver.findElement(By.id("login")).click();
        
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".col-lg-4")));
        List<WebElement>products=driver.findElements(By.cssSelector(".col-lg-4"));
        WebElement prod =products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(ProductName)).findFirst().orElse(null);
        prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();                                                           //ProductCataLoguePage
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
        
       List<WebElement>CartProducts= driver.findElements(By.cssSelector(".cartSection h3"));
       Boolean match=CartProducts.stream().anyMatch(CartProduct->CartProduct.getText().equals(ProductName));
       Assert.assertTrue(match);                                                                                 //CartCheckPage
       driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
       
       Actions a = new Actions(driver);
       wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("[placeholder*='Select']"))));
       a.sendKeys(driver.findElement(By.cssSelector("[placeholder*='Select']")),"india").build().perform();
       driver.findElement(By.cssSelector(".ta-results button:last-of-type")).click();                               //SelectCountryPage
       driver.findElement(By.cssSelector(".actions a")).click();
       wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
       
       String thankYouMessage =driver.findElement(By.cssSelector(".hero-primary")).getText();
       Assert.assertEquals(thankYouMessage, "THANKYOU FOR THE ORDER.");                                     //ThankYouPage
       System.out.println("Bye");
       driver.quit();
       
       
       
       
       
        
        
	}

}
