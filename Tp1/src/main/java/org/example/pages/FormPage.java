package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FormPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // ✅ Constructeur
    public FormPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }


    public void openFormPage(String url) {
        driver.get(url);
    }


    public void enterText(String text) {
        WebElement textField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-text")));
        textField.sendKeys(text);
    }

    public void enterPassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-password")));
        passwordField.sendKeys(password);
    }

    public void enterTextarea(String text) {
        WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("my-textarea")));
        textarea.sendKeys(text);
    }


    public void checkCheckbox() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.id("my-check-2")));
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void selectRadio() {
        WebElement radio = wait.until(ExpectedConditions.elementToBeClickable(By.id("my-radio-2")));
        radio.click();
    }


    public void clickSubmitButton() {
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button")));
        submitButton.click();
    }


    public String getConfirmationMessage() {
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        return message.getText();
    }
}