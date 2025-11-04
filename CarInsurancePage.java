
package Pages;

import org.openqa.selenium.By;
//We import the webdriver to access it
import org.openqa.selenium.WebDriver;
import java.time.Duration;


public class CarInsurancePage {
    private WebDriver driver;

    //We create a Constructor to initialize the WebDriver
    public CarInsurancePage(WebDriver driver) {
        this.driver = driver;
      
        // We use implicit Wait up to 50 seconds for elements to appear before throwing an error
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
    }

    // We use Locators for various elements on the car insurance page
    // Button to proceed without entering car number
    By carnum = By.xpath("//span[text()='Click here ']");
    
    //We will Select city
    By city = By.xpath("//li[@class='gridItem  ']//span[text()='Hyderabad']");
    By company = By.xpath("//li[@class='volkswagen ']//span[text()='VOLKSWAGEN']");
    By model = By.xpath("//li[text()='Virtus']");
    By version = By.xpath("//li[text()='GT Line (999 cc)']");
    By username = By.id("name-form-control");
    By phno = By.id("mobile-form-control");
    By error = By.className("error-msg");

    //We use method to click the "Click here" button without entering car number
    public void clickWithoutCarNumber() {
        driver.findElement(carnum).click();
    }

    //We use Method to fill in car details: city, company, model, and version
    public void fillDetails() {
        driver.findElement(city).click();
        driver.findElement(company).click();
        driver.findElement(model).click();
        driver.findElement(version).click();
    }

    //We use Method to enter invalid contact details (name and phone number)
    public void enterInvalidContact(String name, String num) {
        driver.findElement(username).sendKeys(name);
        driver.findElement(phno).sendKeys(num);
    }


    // Method to retrieve the error message displayed on the page
    public String getErrorMessage() {
        return driver.findElement(error).getText();
    }
}

