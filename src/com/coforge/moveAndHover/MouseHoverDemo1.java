// 1. use testNG framework 
// 2. User should use any browser based on his intrest
// 3. URL should be https://www.spicejet.com/
// 4. move Handover on "add-ons"
// 5. print the content present in "add-ons"
// 6. CLICK ON STUDENT DISCOUNT
// 7. as a tester observe windows handle concept 
// 8. click on terms and condition 
// 9.  read the data.
//10. take SS where ever is required 
//11. PUSH THE ABOVE CODE USING GITBOSH 
//12. run and validate throgh continous integration and continous deployement

package com.coforge.moveAndHover;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.coforge.library.Reusability;
import com.coforge.utility.Helper;

public class MouseHoverDemo1 {
	WebDriver driver;

    @BeforeTest
    public void setup() {
        driver = Helper.startBrowser("Chrome");
        driver.manage().window().maximize();
    }

    @Test
    public void mouseHoverTest() throws Exception {

        driver.get("https://www.spicejet.com/");
        Thread.sleep(5000);
        Reusability.capturedScreenShot(driver, "1_Launch_Application");

        Actions action = new Actions(driver);
        WebElement addons = driver.findElement(By.xpath("//div[text()='Add-ons']"));
        action.moveToElement(addons).perform();
        Thread.sleep(3000);

        List<WebElement> addOnLinks =
                driver.findElements(By.xpath("//div[text()='Add-ons']/following::div//a"));

        System.out.println("Add-ons options are:");
        for (WebElement ele : addOnLinks) {
            System.out.println(ele.getText());
        }

        driver.findElement(By.xpath("//div[text()='Student Discount']")).click();
        Thread.sleep(3000);
        Reusability.capturedScreenShot(driver, "2_Student_Discount_Clicked");
    }

    @AfterTest
    public void teardown() {
        driver.quit();
    }

}
