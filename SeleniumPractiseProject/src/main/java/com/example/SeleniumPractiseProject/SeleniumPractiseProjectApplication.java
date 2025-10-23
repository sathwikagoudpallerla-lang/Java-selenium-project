package com.example.SeleniumPractiseProject;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.github.bonigarcia.wdm.WebDriverManager;

@SpringBootApplication
public class SeleniumPractiseProjectApplication {


	public static void main(String[] args) throws Exception {
		SpringApplication.run(SeleniumPractiseProjectApplication.class, args);
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://github.com/login");
		WebElement element=driver.findElement(By.id("login_field"));
      if(element.isDisplayed()) {
    	  if(element.isEnabled()) {
    		  element.sendKeys("sathwika");
    		  String enterText=element.getAttribute("value");
    		  System.out.println(enterText);
    		  element.sendKeys("Pallerla");
    		  element.clear();
      }
	}
		highlight(driver,driver.findElement(By.id("login_field")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.name("password")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.className("header-logo")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.linkText("Forgot password?")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.partialLinkText("Create an")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.tagName("h1")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.xpath("//label[contains(text(),'Username or email address ')]")));
		Thread.sleep(3000);
		highlight(driver,driver.findElement(By.cssSelector("input[name='commit']")));
	
	}
		//How to handle on click
//		driver.get("https://www.hyrtutorials.com/p/basic-controls.html");
//		Thread.sleep(3000);
//		driver.findElement(By.id("femalerb")).click();
//		driver.findElement(By.id("registerbtn")).click();
//		
		
		//How to handle the drop down 
		 
		/*for single select */
		
		
//		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
//Thread.sleep(4000);
//WebElement elements=driver.findElement(By.id("course"));
//Select courseDropDown=new Select(elements);
//List<WebElement> couseOptions=courseDropDown.getOptions();
//for(WebElement option:couseOptions) {
//	System.out.println("Options are:"+option.getText());
//}
//courseDropDown.selectByIndex(2);
//Thread.sleep(3000);
//courseDropDown.selectByValue("java");
//Thread.sleep(3000);
//courseDropDown.selectByVisibleText("Python");
//Thread.sleep(3000);
//System.out.println(courseDropDown.getFirstSelectedOption().getText());//print latest selected options here
		
		/*For Multi select dropdown*/
//		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
//		Thread.sleep(3000);
//		WebElement elemnets1=driver.findElement(By.id("ide"));
//		Select dropDown= new Select(elemnets1);
//		List<WebElement>options=dropDown.getOptions();
//		for(WebElement option:options) {
//		System.out.println(option.getText());
//	}
//		Thread.sleep(3000);
//		dropDown.selectByIndex(0);
//		Thread.sleep(3000);
//		dropDown.selectByIndex(3);
//		dropDown.selectByValue("ij");
//		Thread.sleep(3000);
//		dropDown.deselectByIndex(0);
//		List<WebElement>selectedOptions=dropDown.getAllSelectedOptions();
//		for(WebElement option:selectedOptions) {
//		System.out.println("Selected Options Are:"+option.getText());
//	}
//	}
 public static void highlight(WebDriver driver,WebElement element) {
	 JavascriptExecutor jsExecutor=(JavascriptExecutor)driver;
	    jsExecutor.executeScript("arguments[0].style.border='3px solid red'", element);
	 
 }
}
