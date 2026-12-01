package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.Keys;
import java.util.List;


public class DynamicControlsPage extends BasePage {
    private final By headerLocator = By.tagName("h4");
    private final By paragraphLocator = By.tagName("p");
    private final By checkboxSubheaderLocator = By.className("subheader");
    private final By checkboxTitleLocator = By.xpath("//div[text()=' A checkbox']");
    private final By checkboxInputTypeLocator = By.xpath("//input[@type='checkbox']");
    private final By titleFromRemovedCheckboxTitle = By.xpath("//div[text()=' A checkbox']");
    private final By removeBtnLocator = By.xpath("//button[text()='Remove']");
    private final By addBtnLocator = By.xpath("//button[text()='Add']");
    private final By inputSubheaderLocator = By.xpath("//h4[text()='Enable/disable']");
    private final By inputLocator = By.xpath("//input[@type='text']");
    private final By enableBtnLocator = By.xpath("//button[text()='Enable']");
    private final By disableBtnLocator = By.xpath("//button[text()='Disable']");
    private final By footerLocator = By.xpath("//div[@style='text-align: center;']");
    private final By seleniumLinkLocator = By.linkText("Elemental Selenium");
    private final By sauceLabsLinkLocator = By.linkText("Sauce Labs");
    private final By waitTextLocator = By.id("loading");
    private final By loadIndicator = By.xpath("//img[@src='/img/ajax-loader.gif']");
    private final By messageLocator = By.xpath("//p[@id='message']");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCorrectHeaderDisplayed(String expectedHeader) {
        return isCorrectElementDisplayed(headerLocator, "Header", expectedHeader);
    }

    public boolean isCorrectParagraphDisplayed(String expectedParagraph) {
        return isCorrectElementDisplayed(paragraphLocator, "Paragraph", expectedParagraph);
    }

    public boolean isCorrectCheckboxSubheaderDisplayed(String expectedSubheader) {
        return isCorrectElementDisplayed(checkboxSubheaderLocator, "Checkbox subheader",  expectedSubheader);
    }

        public boolean isCheckboxWithCorrectTitleDisplayed(String expectedCheckboxTitle) {
        return isCorrectElementDisplayed(checkboxTitleLocator, "Checkbox title", expectedCheckboxTitle);
    }

    public boolean isRemoveButtonDisplayed(String expectedButtonTitle) {
        return isCorrectElementDisplayed(removeBtnLocator, "Remove button", expectedButtonTitle);
                }

    public boolean isRemoveBtnDisplayed(String expectedButtonTitle) {
        return isCorrectElementDisplayed(removeBtnLocator, expectedButtonTitle);
    }

    public boolean isCorrectInputSubheaderDisplayed(String expectedSubheader) {
        return isCorrectElementDisplayed(inputSubheaderLocator, "Input subheader", expectedSubheader);
    }

    public boolean isInputDisplayed() {
        return isVisible(inputLocator, "Input field");
    }

    public boolean isEnableButtonDisplayed(String expectedButtonTitle) {
        return isCorrectElementDisplayed(enableBtnLocator, "Enable button", expectedButtonTitle);
    }

    public boolean isEnableBtnDisplayed(String expectedButtonTitle) {
        return isCorrectElementDisplayed(enableBtnLocator, expectedButtonTitle);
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

    public boolean isCheckboxChecked() {
        WebElement checkbox = find(checkboxInputTypeLocator);
        return checkbox.isSelected();
    }

    public void changeCheckboxState() {
        clickElement(checkboxInputTypeLocator, "Checkbox to change checkbox state");
    }

    public boolean isCheckboxWithTitleDisplayed(String expectedCheckboxTitle) {
        return isCorrectElementDisplayed(checkboxTitleLocator, expectedCheckboxTitle);
    }

    public void clickOnRemoveButton() {
        clickElement(removeBtnLocator, "Remove button");
    }

    public void clickOnAddButton() {
        clickElement(addBtnLocator, "Add button");
    }

    public boolean isWaitTextAndLoadIndicatorDisplayed(String expectedWaitText) {
        WebElement loadingText = find(waitTextLocator);
        WebElement loadingProgressBar = find(loadIndicator);
        return loadingText.isDisplayed()
                && loadingText.getText().equals(expectedWaitText)
                && loadingProgressBar.isDisplayed();
    }

    public boolean waitUntilCheckboxAbsent() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(checkboxInputTypeLocator));
    }

    public WebElement waitUntilAddButtonPresent() {
        return wait.until(ExpectedConditions.elementToBeClickable(addBtnLocator));
    }

    public WebElement waitUntilRemoveButtonPresent() {
        return wait.until(ExpectedConditions.elementToBeClickable(removeBtnLocator));
    }

    public boolean isButtonTitleChangedFromRemoveToAdd(String expectedButtonTitle) {
        waitUntilAddButtonPresent();
        return isCorrectElementDisplayed(addBtnLocator, expectedButtonTitle);
    }

    public boolean isButtonTitleChangedFromAddToRemove(String expectedButtonTitle) {
        waitUntilRemoveButtonPresent();
        return isCorrectElementDisplayed(removeBtnLocator, expectedButtonTitle);
    }

    public boolean isCorrectTextDisplayed(String expectedResult) {
        return isCorrectElementDisplayed(messageLocator, expectedResult);
    }

    public boolean isCorrectTextDisplayedAfterRemoveCheckbox(String expectedTitle) {
        return isCorrectElementDisplayed(titleFromRemovedCheckboxTitle, expectedTitle);
    }

    public int getAmountOfTitleFromCheckboxes() {
        List<WebElement> titles = findElements(titleFromRemovedCheckboxTitle);
        int amountOfTitles = titles.size();
        logger.info("amountOfTitles = {}", amountOfTitles);
        return amountOfTitles;
    }

    public boolean isInputEnabled() {
        WebElement inputField = find(inputLocator);
        return inputField.isEnabled();
    }

    public WebElement waitUntilInputFieldClickable() {
        return wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
    }

    public boolean waitUntilInputFieldIsNotClickable() {
        return wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(inputLocator)));
    }

    public void clickOnEnableButton() {
        clickElement(enableBtnLocator, "Enable button");
    }

    public WebElement waitUntilDisableButtonPresent() {
        return wait.until(ExpectedConditions.elementToBeClickable(disableBtnLocator));
    }

    public boolean isButtonTitleChangedFromEnableToDisable(String expectedButtonTitle) {
        waitUntilDisableButtonPresent();
        return isCorrectElementDisplayed(disableBtnLocator, expectedButtonTitle);
    }

    public void enterValueIntoInputField(String value) {
        type(inputLocator, value, "Input field");
    }

    public String getEnteredValueOfInputField() {
        WebElement inputField = find(inputLocator);
        return inputField.getAttribute("value");
    }

    public void clickOnDisableButton() {
        clickElement(disableBtnLocator, "Disable button");
    }

    public WebElement waitUntilEnableButtonPresent() {
        return wait.until(ExpectedConditions.elementToBeClickable(enableBtnLocator));
    }

    public boolean isButtonTitleChangedFromDisableToEnable(String expectedButtonTitle) {
        waitUntilEnableButtonPresent();
        return isCorrectElementDisplayed(enableBtnLocator, expectedButtonTitle);
    }

    public void focusCheckbox() {
        WebElement targetCheckbox = find(checkboxInputTypeLocator);
        focusElement(targetCheckbox);
    }

    public boolean isCheckboxFocused() {
        WebElement targetCheckbox = find(checkboxInputTypeLocator);
        return isElementActive(targetCheckbox);
    }

    public void pressSpaceOnCheckbox() {
        pressKey(Keys.SPACE ,checkboxInputTypeLocator, "Checkbox to check it");
    }

    public void focusRemoveBtn() {
        WebElement removeBtn = find(removeBtnLocator);
        focusElement(removeBtn);
    }

    public boolean isRemoveBtnFocused() {
        WebElement removeBtn = find(removeBtnLocator);
        return isElementActive(removeBtn);
    }

    public void pressEnterOnRemoveBtn() {
        pressKey(Keys.ENTER ,removeBtnLocator, "Remove button to click it");
    }

    public void focusAddBtn() {
        WebElement addBtn = find(addBtnLocator);
        focusElement(addBtn);
    }

    public boolean isAddBtnFocused() {
        WebElement addButton = find(addBtnLocator);
        return isElementActive(addButton);
    }

    public void pressEnterOnAddBtn() {
        pressKey(Keys.ENTER ,addBtnLocator, "Add button to click it");
    }

    public void focusEnableBtn() {
        WebElement enableBtn = find(enableBtnLocator);
        focusElement(enableBtn);
    }

    public boolean isAEnableBtnFocused() {
        WebElement enableButton = find(enableBtnLocator);
        return isElementActive(enableButton);
    }

    public void pressEnterOnEnableBtn() {
        pressKey(Keys.ENTER ,enableBtnLocator, "Enable button to click it");
    }

    public void focusInputField() {
        WebElement inputField = find(inputLocator);
        focusElement(inputField);
    }

    public boolean isInputFieldFocused() {
        WebElement inputField = find(inputLocator);
        return isElementActive(inputField);
    }

    public void focusDisableBtn() {
        WebElement disableBtn = find(disableBtnLocator);
        focusElement(disableBtn);
    }

    public boolean isDisableBtnFocused() {
        WebElement disableBtn = find(disableBtnLocator);
        return isElementActive(disableBtn);
    }

    public void pressEnterOnDisableBtn() {
        pressKey(Keys.ENTER ,disableBtnLocator, "Disable button to click it");
    }

}
