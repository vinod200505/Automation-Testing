package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RadioButtonPage {

    WebDriver driver;

    By yesRadio = By.xpath("//label[@for='yesRadio']");
    By impressiveRadio = By.xpath("//label[@for='impressiveRadio']");
    By noRadio = By.id("noRadio");
    By resultText = By.className("text-success");

    public RadioButtonPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.get("https://demoqa.com/radio-button");
    }

    public void clickYes() {
        driver.findElement(yesRadio).click();
    }

    public void clickImpressive() {
        driver.findElement(impressiveRadio).click();
    }

    public boolean isNoDisabled() {
        return !driver.findElement(noRadio).isEnabled();
    }

    public String getResult() {
        return driver.findElement(resultText).getText();
    }
}