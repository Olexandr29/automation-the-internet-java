package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends  BasePage {

    private final By loginLink = By.linkText("Form Authentication");
    private final By dropdownLink = By.linkText("Dropdown");
    private final By checkboxLink = By.linkText("Checkboxes");
    private final By brokenImagesLink = By.linkText("Broken Images");
    private final By dynamicControlsLink = By.linkText("Dynamic Controls");
    private final By javaScriptAlertsLink = By.linkText("JavaScript Alerts");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public LoginPage openLoginPage() {
        clickElement(loginLink, "LoginLink");
        return new LoginPage(driver);
    }

    public DropdownPage openDropdownPage() {
        clickElement(dropdownLink, "DropdownLink");
        return new DropdownPage(driver);
    }

    public CheckboxPage openCheckboxPage() {
        clickElement(checkboxLink, "CheckboxLink");
        return new CheckboxPage(driver);
    }

    public BrokenImagesPage openBrokenImagesPage() {
        clickElement(brokenImagesLink, "Broken Images Link");
        return new BrokenImagesPage(driver);
    }

    public DynamicControlsPage openDynamicControlsPage() {
        clickElement(dynamicControlsLink, "Dynamic Controls Link");
        return new DynamicControlsPage(driver);
    }

    public boolean isDropdownLinkVisible() {
        return isVisible(dropdownLink, "the Dropdown link");
    }

    public JavaScriptAlertsPage openJavaScriptAlertPage() {
        clickElement(javaScriptAlertsLink, "JavaScript Alerts Link");
        return new JavaScriptAlertsPage(driver);
    }

}
