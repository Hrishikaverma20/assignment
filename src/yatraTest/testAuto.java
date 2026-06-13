package yatraTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testAuto {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		
		//Remove Pop Message
		ChromeOptions options = new ChromeOptions();

		options.addArguments("--disable-notifications");
		
		WebDriver driver= new ChromeDriver(options);
		
		driver.manage().window().maximize();
				
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		
		driver.get("https://www.yatra.com/");
		
		System.out.println("Website URL name:"+ driver.getTitle());
		
		//Round Trip
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[@aria-label='Round Trip']"))).click();
		
		//Departure date
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiBox-root css-8hsq1d' and .//p[normalize-space()='Departure From']]"))).click();
		
		//Select BLR
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='newclick css-8atqhb' and .//span[normalize-space()='BLR']]"))).click();
		
		//Going To
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiBox-root css-8hsq1d' and .//p[normalize-space()='Going To']]"))).click();
		
		//Select BOM
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='newclick css-8atqhb' and .//span[normalize-space()='BOM']]"))).click();
		
		//Departure Date
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiBox-root css-4g6ai3' and .//span[normalize-space()='Departure Date']]"))).click();
		
		//Select date
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Choose Monday, June 15th, 2026']"))).click();		
		
		//Return Date
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'MuiBackdrop-root')]")));
		
		//Select date
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@aria-label='Choose Saturday, June 20th, 2026']"))).click();
		
		//Traveller & Class
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'MuiBox-root css-uegpw5')]"))).click();
				
		//Done
		driver.findElement(By.xpath("//div//button[normalize-space()='Done']")).click();
		Thread.sleep(3000);
		
		//CheckBox
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
		Thread.sleep(3000);
		
		//Search
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();
		
		//Select SpiceJet Flight
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement spiceJet =w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@title,'SpiceJet')]")));
		spiceJet.click();
		
		System.out.println(driver.findElements(By.xpath("//*[contains(text(),'SpiceJet')]")).size());
		
	    //Select Flight 
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='radio' and contains(@value,'BLRBOMSG269SA20260615_SGAPI')]"))).click();
		
		//Select Return Flight
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='radio' and contains(@value,'BOMBLRSG559SA20260620_SGAPI')]"))).click();

		//View Fare Result
		driver.findElement(By.xpath("//button[normalize-space()='View Fares']")).click();
		Thread.sleep(2000);
		
		//Fare Options 
		driver.findElement(By.xpath("//button[@class='drtbf-book-btn']")).click();
		Thread.sleep(2000);
		
		//Fare Options Return Flight
		WebDriverWait waitFare = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement bookNow =driver.findElement(By.xpath("//button[@class='drtbf-book-btn' and .//div[normalize-space()='Book Now']]"));
		waitFare.until(ExpectedConditions.elementToBeClickable(bookNow));
		bookNow.click();
		
		//Successfully Message
		System.out.println("Test Completed Successfully");		
		Thread.sleep(10000);
		
		// Browser close
		driver.quit();
	}

}
