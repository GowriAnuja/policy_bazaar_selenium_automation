package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Constructor to initialize WebDriver
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

     // Method to click on Car Insurance
	  public void clickCarInsurance() {
	  driver.findElement(By.xpath("//p[text()='Car']")).click(); }
	 

    // Method to click on Health Insurance
	 public void clickHealthInsurance() 
	 {
	 driver.findElement(By.xpath("//p[text()='Health']")).click(); 
	 }
	 

		 //We use method click on the image logo
		 public void clickImage() 
		 {
		  
		  driver.findElement(By.xpath("//img[@alt='policybazaar']")).click(); 
		  
		 }
		 
	
		
	}
	 


