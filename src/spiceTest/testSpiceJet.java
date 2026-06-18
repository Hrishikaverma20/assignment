package spiceTest;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testSpiceJet {

	public static void main(String[] args) throws InterruptedException{
		
		WebDriverManager.chromedriver().setup();		
		//ChromeOptions
		ChromeOptions options = new ChromeOptions();
		//Add notifications + popups block for stability
		Map<String, Object> prefs = new HashMap<>();		
        prefs.put("profile.default_content_setting_values.geolocation", 2);
        // 1 = Allow // 2 = Block
        options.setExperimentalOption("prefs", prefs);        
		options.addArguments("--disable-notifications");		
		WebDriver driver = new ChromeDriver(options);		
		driver.manage().window().maximize();		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));		
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(20));		
		driver.get("https://www.spicejet.com/");		
		System.out.println(driver.getTitle());
		
		//Test Start Message
		System.out.println("===== TEST STARTED =====");
		
		//Radio Button --- Round Trip		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='css-1dbjc4n r-zso239'])[2]"))).click();
		
		//From Destination
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='to-testID-origin']"))).click();
		
		//Select Mumbai Destination
		WebElement fromDropdown=driver.findElement(By.xpath("//div[normalize-space()='Chhatrapati Shivaji Maharaj International Airport']"));
		wait.until(ExpectedConditions.elementToBeClickable(fromDropdown)).click();
		String fromName = "Chhatrapati Shivaji Maharaj International Airport";
		System.out.println("From Destination: " + fromName);			
		
		//To Destination
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='to-testID-destination']"))).click();
		
		//Select Delhi Destination
		WebElement toDropdown=driver.findElement(By.xpath("//div[normalize-space()='Indira Gandhi International Airport']"));
		wait.until(ExpectedConditions.elementToBeClickable(toDropdown)).click();
		String toName = "Indira Gandhi International Airport";
		System.out.println("To Destination: " + toName);
				
	    //Departure Date		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-testid='undefined-calendar-day-20'])[1]"))).click();
		
		//Return Date
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@data-testid='undefined-calendar-day-24'])[1]"))).click();
		
		//Passengers 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='home-page-travellers']"))).click();
		
		//Select Passenger Adult --- Using loop conditions
		int adultsRequired = 3;
		for (int i = 1; i < adultsRequired; i++) {
		    driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
		}
		
		//Currency
		driver.findElement(By.xpath("//div[normalize-space()='Currency']")).click();
		
		WebDriverWait waitCurrency= new WebDriverWait(driver, Duration.ofSeconds(20));
		
		WebElement currencyDropdown = driver.findElement(By.xpath("(//div[@class='css-76zvg2 r-homxoj r-ubezar'][normalize-space()='USD'])[1]"));
		
		waitCurrency.until(ExpectedConditions.elementToBeClickable(currencyDropdown));		
		
		currencyDropdown.click();	
        
		//Radio Button 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='css-1dbjc4n r-7o8qx1'])[4]"))).click();
		
		//Search Flight
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-z2wwpe r-1loqt21 r-18u37iz r-1777fci r-d9fdf6 r-1w50u8q r-ah5dr5 r-1otgn73']"))).click();
		
		//Terms & Conditions
		//CheckBox
		WebDriverWait waitBox= new WebDriverWait(driver, Duration.ofSeconds(20));
		waitBox.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-1loqt21 r-18u37iz r-1otgn73']//div[@class='css-1dbjc4n r-zso239']"))).click();		
		//Continue
		waitBox.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='css-1dbjc4n r-1awozwy r-z2wwpe r-1loqt21 r-18u37iz r-1777fci r-d9fdf6 r-1w50u8q r-ah5dr5 r-1otgn73']"))).click();
		
		//Check Ticket-DashBoard visible or not
		WebElement ticketDisplay=driver.findElement(By.xpath("//div[@class='css-1dbjc4n r-1kihuf0 r-13awgt0 r-ometjm']"));
		Assert.assertTrue(ticketDisplay.isDisplayed(),"Ticket dashboard not visible");
								
		//Continue
		WebDriverWait waitBtn = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement continueBtn = waitBtn.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@data-testid='continue-search-page-cta']")));
		continueBtn.click();
		
		//Test Completed Message
		System.out.println("===== Test Completed Successfully =====");
		Thread.sleep(5000);
		
		//Browser Close
		driver.quit();
				
		}				
	}


