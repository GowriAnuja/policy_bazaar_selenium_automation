package tests;
//we Imported required classes
import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Pages.CarInsurancePage;
import Pages.HealthInsurancePage;
import Pages.HomePage;



public class InsuranceTest {

	public static void main(String[] args) throws InterruptedException 
	{
		        // Launching Edge browser
				WebDriver driver = new EdgeDriver();
				// Setting implicit wait for 20 seconds
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				// Opening PolicyBazaar website
				driver.get("https://www.policybazaar.com/");
				// Maximizing browser window
				driver.manage().window().maximize();   
         
				// Creating object for HomePage and clicking on Car Insurance
				HomePage home = new HomePage(driver);
                home.clickCarInsurance(); 
				  
                // Navigating to Car Insurance page and filling details
                CarInsurancePage car = new CarInsurancePage(driver); 
				car.clickWithoutCarNumber(); 
				car.fillDetails();
				// Entering invalid contact details to test validation
				car.enterInvalidContact("Test User","123");
				 
				// Taking screenshot of the current page
				TakesScreenshot ts = (TakesScreenshot)driver; File sourcefile =
				ts.getScreenshotAs(OutputType.FILE); File targetfile = new
				File(System.getProperty("user.dir")+"\\screenshot\\fullpage1.png");
				  
				sourcefile.renameTo(targetfile);
				 
				// Waiting for 2 seconds
        		Thread.sleep(2000);
        		
        		// Navigating back to homepage and clicking on Health Insurance
        		home.clickImage();
        		home.clickHealthInsurance();
                
        		// Creating object for HealthInsurancePage
        		HealthInsurancePage health = new HealthInsurancePage(driver);
               
        		// Getting list of health plan names and printing them
        		List<String> plans = health.getHealthPlanNames();
                System.out.println("Health Insurance Menu Items:");
                plans.forEach(System.out::println);
                
                
           
                //Waiting for 3 seconds before closing browser
                Thread.sleep(3000);
                // Closing the browser
                driver.quit();
            }
	}
