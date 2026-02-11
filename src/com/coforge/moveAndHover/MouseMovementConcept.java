package com.coforge.moveAndHover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.coforge.library.Reusability;
import com.coforge.utility.Helper;

public class MouseMovementConcept {

	public static void main(String[] args) throws Exception {
		WebDriver driver = Helper.startBrowser("chrome");
		driver.manage().window().maximize();
        driver.get("https://www.easemytrip.com/flights.html?utm_campaign=788997081&utm_source=g_c&utm_medium=cpc&utm_term=e_easemytrip&adgroupid=39319940377&gad_source=1&gad_campaignid=788997081&gbraid=0AAAAADo_0-imWLXt50Lq7S2KTDwlmn8AE&gclid=EAIaIQobChMI9t3rjKW_kgMVx6NmAh1f9SNAEAAYASAAEgJgy_D_BwE");
		
        Reusability.capturedScreenShot(driver,"1. launch Easymytrip Application");
        
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).build().perform();
        Thread.sleep(2000);
        
        driver.findElement(By.xpath("//span[normalize-space()='Customer Login']")).click();
        Reusability.capturedScreenShot(driver,"2. logout Easymytrip Application");
        Thread.sleep(2000);
        driver.quit();
        
        
        

	}

}
