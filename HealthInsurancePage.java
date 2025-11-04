

package Pages;
import java.util.List;

import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.time.Duration;
 
public class HealthInsurancePage 
{
		WebDriver driver;
		
 
		   // Locator for the "Health" icon on the homepage
		   By healthIcon = By.xpath("//p[text()='Health']");
		   // Locator for the list of health plan elements (tabs or items)
		   By planElements = By.xpath("//ul[@class='_topPlansWrapper__tabContainer__tabItem_1wbw0_48']");
 
		   // Constructor to initialize the WebDriver and set an implicit wait
		    public HealthInsurancePage(WebDriver driver) {
		        this.driver = driver;
		        // Waits up to 10 seconds for elements to appear before throwing an error
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		    }
 
		    // Opens the PolicyBazaar homepage
		    public void openPolicyBazaarHome() {
		        driver.get("https://www.policybazaar.com");
		    }
		    // Clicks on the "Health" icon to navigate to health insurance section
		    public void clickHealthIcon() {
		        driver.findElement(healthIcon).click();
		    }
 
		    // Opens a specific Teams message link (this seems unrelated to health insurance)
		    public void openHealthInsurancePage() {
		        driver.get("https://teams.microsoft.com/l/message/19:db875143-462a-4b7f-8849-5d0584af7d7a_edbc34b0-5d41-4237-b120-07c3077cb362@unq.gbl.spaces/1759483611027?context=%7B%22contextType%22%3A%22chat%22%7D");
		    }
 
		    // Retrieves the names of health plans displayed on the page
		    public List<String> getHealthPlanNames() {
		    	// Finds all elements matching the health plan locator
		    	List<WebElement> elements = driver.findElements(planElements);
		    	// Creates a list to store the plan names
		    	List<String> planNames = new ArrayList<>();
		    	// Loops through each element and adds its text to the list if it's not empty
		    	for (WebElement el : elements) {
		            String text = el.getText().trim();
		            if (!text.isEmpty()) {
		                planNames.add(text);
		            }
		        }
		    	// Returns the list of plan names
		        return planNames;
		    }
		}



