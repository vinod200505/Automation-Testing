package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckBoxPage {

    WebDriver driver;

    By expandAll = By.cssSelector(".rct-option-expand-all");
    By homeCheckbox = By.xpath("//span[@class='rct-title' and text()='Home']");
    By result = By.id("result");

    public CheckBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.get("https://demoqa.com/checkbox");
    }

    public void expandAllNodes() {
        driver.findElement(expandAll).click();
    }

    public void selectHome() {
        driver.findElement(homeCheckbox).click();
    }

    public boolean isResultDisplayed() {
        return driver.findElement(result).isDisplayed();
    }
}