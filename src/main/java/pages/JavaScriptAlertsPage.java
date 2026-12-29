package pages;

import components.FooterComponent;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class JavaScriptAlertsPage extends BasePage {

    private final FooterComponent footer;

    private final By
            headerLocator = By.cssSelector("a.home-link"),
            h3headingLocator = By.tagName("h3"),
            paragraphLocator = By.tagName("p"),
            buttonsLocator = By.tagName("button"),
            alertBtnLocator = By.xpath("//button[text()='Click for JS Alert']"),
            confirmBtnLocator = By.xpath("//button[text()='Click for JS Confirm']"),
            promptBtnLocator = By.xpath("//button[text()='Click for JS Prompt']"),
            h4headingLocator = By.tagName("h4"),
            resultLocator = By.id("result");

    public JavaScriptAlertsPage(WebDriver driver) {
        super(driver);
        this.footer = new FooterComponent(driver);
    }

    public FooterComponent getFooter() {
        return footer;
    }

    public String getFullHeader() {
        String before = getPseudoElementContent(headerLocator, "::before");
        String after = getPseudoElementContent(headerLocator, "::after");
         String full = before + " " + after;
        System.out.println("full =" + full);
        return full;
    }

    public boolean isCorrectHeaderDisplayed(String expectedHeader) {
        return isVisible(headerLocator, "Header") &&
                expectedHeader.equals(getFullHeader());
    }

    public boolean isHeaderLinkCorrect(String expectedHeaderLink, String expectedLinkUrl) {
        String before = getPseudoElementContent(headerLocator, "::before");
        WebElement element = find(headerLocator);
        return expectedHeaderLink.equals(before) && "a".equals(element.getTagName())
                && expectedLinkUrl.equals(element.getAttribute("href"));
    }

    public boolean isHeaderTextCorrect(String expectedHeaderText) {
        String after = getPseudoElementContent(headerLocator, "::after");
        return expectedHeaderText.equals(after);
    }

    public boolean isCorrectH3HeadingDisplayed(String expectedH3Heading) {
        return isCorrectElementDisplayed(h3headingLocator, "H3 Heading", expectedH3Heading);
    }

    public boolean isCorrectParagraphDisplayed(String expectedParagraph) {
        return isCorrectElementDisplayed(paragraphLocator, "Paragraph" , expectedParagraph);
    }

    public int getButtonsAmount() {
        List<WebElement> buttons = findElements(buttonsLocator);
        return buttons.size();
    }

    public boolean isCorrectAlertButtonDisplayed(String expectedAlertTitle) {
        return isCorrectElementDisplayed(alertBtnLocator, "Alert button", expectedAlertTitle);
    }

    public boolean isCorrectConfirmButtonDisplayed(String expectedConfirmTitle) {
        return isCorrectElementDisplayed(confirmBtnLocator, "Confirm button", expectedConfirmTitle);
    }

    public boolean isCorrectPromptButtonDisplayed(String expectedPromptTitle) {
        return isCorrectElementDisplayed(promptBtnLocator, "Prompt button", expectedPromptTitle);
    }

    public boolean isCorrectH4HeadingDisplayed(String expectedH4Heading) {
        return isCorrectElementDisplayed(h4headingLocator, "H4 Heading", expectedH4Heading);
    }

    public void clickOnJavaScriptAlert() {
        clickElement(alertBtnLocator, "Alert button");
    }

    public void clickOnJavaScriptConfirm() {
        clickElement(confirmBtnLocator, "Confirm button");
    }

    public void clickOnJavaScriptPrompt() {
        clickElement(promptBtnLocator, "Prompt button");
    }

    public Alert waitUntilPopupOpened() {
       return wait.until(ExpectedConditions.alertIsPresent());
    }

    public String getResultMessage() {
        return getElementTextContent(resultLocator);
    }

    public String getInitialResultText() {
        return getElementTextWithoutWait(resultLocator);
    }

    public void focusAlertBtn() {
        WebElement alertBtn = find(alertBtnLocator);
        focusElement(alertBtn);
    }

    public boolean isAlertBtnFocused() {
        WebElement alertBtn = find(alertBtnLocator);
        return isElementActive(alertBtn);
    }

    public void pressEnterOnAlertBtn() {
        pressKey(Keys.ENTER, alertBtnLocator, "Alert button");
    }

    public void focusConfirmBtn() {
        WebElement confirmBtn = find(confirmBtnLocator);
        focusElement(confirmBtn);
    }

    public boolean isConfirmBtnFocused() {
        WebElement confirmBtn = find(confirmBtnLocator);
        return isElementActive(confirmBtn);
    }

    public void pressSpaceOnConfirmBtn() {
        pressKey(Keys.SPACE, confirmBtnLocator, "Confirm button");
    }

    public void focusPromptButton() {
        WebElement promptBtn = find(promptBtnLocator);
        focusElement(promptBtn);
    }

    public boolean isPromptBtnFocused() {
        WebElement promptBtn = find(promptBtnLocator);
        return isElementActive(promptBtn);
    }

    public void pressEnterOnPromptBtn() {
        pressKey(Keys.ENTER, promptBtnLocator, "Prompt button");
    }













}
