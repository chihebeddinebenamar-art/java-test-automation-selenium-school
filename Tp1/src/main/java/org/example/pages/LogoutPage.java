package org.example.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LogoutPage {
    private WebDriver driver;
    private WebDriverWait wait;




    public LogoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void clickLogoutButton(){
        WebElement logoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("a.button.secondary.radius"))
        );
        logoutButton.click();

    }

     public String getSuccessMessage(){
        WebElement successMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
        );
        return successMessage.getText();

    }

    public boolean isOnLoginPage(){
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("username")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}



