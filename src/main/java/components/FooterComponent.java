package components;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class FooterComponent extends BasePage {

    private final By footerLocator = By.xpath("//div[@style='text-align: center;']");
    private final By seleniumLinkLocator = By.linkText("Elemental Selenium");
    private final By sauceLabsLinkLocator = By.linkText("Sauce Labs");

    public FooterComponent(WebDriver driver) {
        super(driver);
    }

    public boolean isCorrectFooterDisplayed(String expectedFooter) {
        return isCorrectElementDisplayed(footerLocator, "Footer", expectedFooter);
    }

    public boolean isCorrectSeleniumLinkDisplayed(String expectedLink) {
        return isCorrectElementDisplayed(seleniumLinkLocator, "Elemental Selenium link", expectedLink);
    }

    public boolean isCorrectSauceLabsLinkDisplayed(String expectedLink) {
        return isCorrectElementDisplayed(sauceLabsLinkLocator, "Sauce Labs link", expectedLink);
    }

}
