package tests;

import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicControlsPage;
import testData.DynamicControlsData;
import static org.testng.Assert.*;

@Test(groups = {"regression"})
@Feature("Dynamic Controls")
public class DynamicControlsTest extends BaseTest {

    private DynamicControlsPage dynamicControlsPage;

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    @Step("Open the Dynamic Controls page")
    public void openDynamicControlsPage() {
        dynamicControlsPage = homePage.openDynamicControlsPage();
    }

    @Test(groups = {"smoke"})
    public void TC38VerifyPageContent() {
        assertEquals(driver.getCurrentUrl(), DynamicControlsData.DYNAMIC_CONTROLS_URL, "The Dynamic Controls page should be opened");
        assertEquals(dynamicControlsPage.isPageLoaded(), true, "The Dynamic Controls page should be loaded successfully and the document readyState should be complete");
        assertEquals(dynamicControlsPage.isCorrectHeaderDisplayed(DynamicControlsData.HEADER), true, String.format("The correct header '%s' should be displayed", DynamicControlsData.HEADER));
        assertEquals(dynamicControlsPage.isCorrectParagraphDisplayed(DynamicControlsData.PARAGRAPH), true, "The correct paragraph should be displayed");
        assertEquals(dynamicControlsPage.isCorrectCheckboxSubheaderDisplayed(DynamicControlsData.CHECKBOX_SUBHEADER), true,  String.format("The correct subheader '%s' should be displayed", DynamicControlsData.CHECKBOX_SUBHEADER));
        assertEquals(dynamicControlsPage.isCheckboxWithCorrectTitleDisplayed(DynamicControlsData.CHECKBOX_TITLE), true, String.format("The correct checkbox title '%s' should be displayed", DynamicControlsData.CHECKBOX_TITLE));
        assertEquals(dynamicControlsPage.isRemoveButtonDisplayed(DynamicControlsData.REMOVE_BUTTON_TITLE), true, String.format("The button '%s' should be displayed", DynamicControlsData.REMOVE_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectInputSubheaderDisplayed(DynamicControlsData.INPUT_SUBHEADER), true, String.format("The correct input subheader '%s' should be displayed", DynamicControlsData.INPUT_SUBHEADER));
        assertEquals(dynamicControlsPage.isInputDisplayed(), true, "The input field should be displayed");
        assertEquals(dynamicControlsPage.isEnableButtonDisplayed(DynamicControlsData.ENABLE_BUTTON_TITLE), true, String.format("The button '%s' should be displayed", DynamicControlsData.ENABLE_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectFooterDisplayed(DynamicControlsData.FOOTER), true, String.format("The correct header '%s' should be displayed", DynamicControlsData.FOOTER));
        assertEquals(dynamicControlsPage.isCorrectSeleniumLinkDisplayed(DynamicControlsData.SELENIUM_LINK_TITLE), true, String.format("The correct link '%s' should be displayed", DynamicControlsData.SELENIUM_LINK_TITLE));
        assertEquals(dynamicControlsPage.isCorrectSauceLabsLinkDisplayed(DynamicControlsData.SAUCE_LABS_LINK_TITLE), true, String.format("The correct link '%s' should be displayed",DynamicControlsData.SAUCE_LABS_LINK_TITLE));
    }

    @Test
    public void TC39VerifyCheckboxInitialStateAndChanges() {
        Allure.step("Observe the Checkbox initial state");
        assertEquals(dynamicControlsPage.isCheckboxChecked(), DynamicControlsData.IS_CHECKBOX_INITIALLY_CHECKED, "The initial state of the checkbox should be unchecked");
        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The checkbox should be checked after first click");
        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), false, "The checkbox should be unchecked after second click");
    }

    private void verificationAfterRemoveBtnClick() {
        assertEquals(dynamicControlsPage.isWaitTextAndLoadIndicatorDisplayed(DynamicControlsData.LOADING_TEXT), true, String.format("The text '%s' and indeterminate progress bar should be displayed", DynamicControlsData.LOADING_TEXT));
        assertEquals(dynamicControlsPage.waitUntilCheckboxAbsent(), true, "The checkbox should be removed and not displayed at the page");
        assertEquals(dynamicControlsPage.isButtonTitleChangedFromRemoveToAdd(DynamicControlsData.ADD_BUTTON_TITLE), true, String.format("The button title '%s' should be changed to '%s'", DynamicControlsData.REMOVE_BUTTON_TITLE, DynamicControlsData.ADD_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectTextDisplayed(DynamicControlsData.MESSAGE_AFTER_REMOVE), true, String.format("The text '%s' should be displayed", DynamicControlsData.MESSAGE_AFTER_REMOVE));
    }

        private void verificationAfterAddBtnClick() {
        assertEquals(dynamicControlsPage.isWaitTextAndLoadIndicatorDisplayed(DynamicControlsData.LOADING_TEXT), true, String.format("The text '%s' and indeterminate progress bar should be displayed", DynamicControlsData.LOADING_TEXT));
        assertEquals(dynamicControlsPage.isCheckboxWithTitleDisplayed(DynamicControlsData.CHECKBOX_TITLE), true, String.format("The correct checkbox title '%s' should be displayed", DynamicControlsData.CHECKBOX_TITLE));
        assertEquals(dynamicControlsPage.isCheckboxChecked(), false, "The checkbox should have unchecked state");
        assertEquals(dynamicControlsPage.isButtonTitleChangedFromAddToRemove(DynamicControlsData.REMOVE_BUTTON_TITLE), true, String.format("The button title '%s' should be changed to '%s'", DynamicControlsData.ADD_BUTTON_TITLE, DynamicControlsData.REMOVE_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectTextDisplayed(DynamicControlsData.MESSAGE_AFTER_ADD), true, String.format("The text '%s' should be displayed", DynamicControlsData.MESSAGE_AFTER_ADD));
    }

    private void verificationAfterEnableButtonClick() {
        assertEquals(dynamicControlsPage.isWaitTextAndLoadIndicatorDisplayed(DynamicControlsData.LOADING_TEXT), true, String.format("The text '%s' and indeterminate progress bar should be displayed", DynamicControlsData.LOADING_TEXT));
        dynamicControlsPage.waitUntilInputFieldClickable();
        assertEquals(dynamicControlsPage.isInputEnabled(), true, "The state of the input field should became enabled");
        assertEquals(dynamicControlsPage.isButtonTitleChangedFromEnableToDisable(DynamicControlsData.DISABLE_BUTTON_TITLE), true,  String.format("The button title '%s' should changed to '%s'", DynamicControlsData.ENABLE_BUTTON_TITLE, DynamicControlsData.DISABLE_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectTextDisplayed(DynamicControlsData.MESSAGE_AFTER_ENABLE), true, String.format("The text '%s' should be displayed", DynamicControlsData.MESSAGE_AFTER_ENABLE));
    }

    private void verificationAfterDisableButtonClick() {
        assertEquals(dynamicControlsPage.isWaitTextAndLoadIndicatorDisplayed(DynamicControlsData.LOADING_TEXT), true, String.format("The text '%s' and indeterminate progress bar should be displayed", DynamicControlsData.LOADING_TEXT));
        dynamicControlsPage.waitUntilInputFieldIsNotClickable();
        assertEquals(dynamicControlsPage.isInputEnabled(), false, "The state of the input field should became disabled");
        assertEquals(dynamicControlsPage.isButtonTitleChangedFromDisableToEnable(DynamicControlsData.ENABLE_BUTTON_TITLE), true, String.format("The button title '%s' should be changed to '%s'", DynamicControlsData.DISABLE_BUTTON_TITLE, DynamicControlsData.ENABLE_BUTTON_TITLE));
        assertEquals(dynamicControlsPage.isCorrectTextDisplayed(DynamicControlsData.MESSAGE_AFTER_DISABLE), true, String.format("The text '%s' should be displayed", DynamicControlsData.MESSAGE_AFTER_DISABLE));
    }

        @Test
    public void TC40RemoveAndAddCheckbox() {
        Allure.step("Observe the Checkbox initial state");
        assertEquals(dynamicControlsPage.isCheckboxChecked(), DynamicControlsData.IS_CHECKBOX_INITIALLY_CHECKED, "The initial state of the checkbox should be unchecked");
        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();
        dynamicControlsPage.clickOnAddButton();
        verificationAfterAddBtnClick();
    }

    @Test
    public void TC41RemoveAndAddCheckedCheckbox() {
        Allure.step("Observe the Checkbox initial state");
        assertEquals(dynamicControlsPage.isCheckboxChecked(), DynamicControlsData.IS_CHECKBOX_INITIALLY_CHECKED, "The initial state of the checkbox should be unchecked");
        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The checkbox should became checked");
        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();
        dynamicControlsPage.clickOnAddButton();
        verificationAfterAddBtnClick();
            logger.info("Step 5");
        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The checkbox should became checked");
        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();
        assertEquals(dynamicControlsPage.isCorrectTextDisplayedAfterRemoveCheckbox(DynamicControlsData.CHECKBOX_TITLE), true, String.format("The text '%s' should be displayed at the page", DynamicControlsData.CHECKBOX_TITLE));
            logger.info("Step 6");
            dynamicControlsPage.clickOnAddButton();
        verificationAfterAddBtnClick();
        assertEquals(dynamicControlsPage.isCorrectTextDisplayedAfterRemoveCheckbox(DynamicControlsData.CHECKBOX_TITLE), true, String.format("The text '%s' should be displayed at the page", DynamicControlsData.CHECKBOX_TITLE));
            logger.info("Step 7");
        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The checkbox should became checked");
        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();
        assertEquals(dynamicControlsPage.getAmountOfTitleFromCheckboxes(), 2, String.format("The text '%s' should be displayed 2 times at the page", DynamicControlsData.CHECKBOX_TITLE));
    }

    @Test
    public void TC42EnableAndDisableInputField() {
        Allure.step("Observe the Input field initial state");
        assertEquals(dynamicControlsPage.isInputEnabled(), DynamicControlsData.IS_INPUT_INITIALLY_ENABLED, "The initial state of the input field should be disabled.");

        dynamicControlsPage.clickOnEnableButton();
        verificationAfterEnableButtonClick();
        dynamicControlsPage.enterValueIntoInputField(DynamicControlsData.INPUT_TEXT_MIXED_CASE);
        assertEquals(dynamicControlsPage.getEnteredValueOfInputField(), DynamicControlsData.INPUT_TEXT_MIXED_CASE, String.format("The entered text '%s' should displayed into the input field", DynamicControlsData.INPUT_TEXT_MIXED_CASE));

        dynamicControlsPage.clickOnDisableButton();
        verificationAfterDisableButtonClick();
        assertEquals(dynamicControlsPage.getEnteredValueOfInputField(), DynamicControlsData.INPUT_TEXT_MIXED_CASE, String.format("The entered text '%s' should displayed into the input field", DynamicControlsData.INPUT_TEXT_MIXED_CASE));
    }

    @Test
    public void TC43VerifyCheckboxSectionStateAfterRefresh() {
        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();

        dynamicControlsPage.refreshPage();
        assertEquals(dynamicControlsPage.isCheckboxWithTitleDisplayed(DynamicControlsData.CHECKBOX_TITLE), true, "The checkbox should be displayed");
        assertEquals(dynamicControlsPage.isCheckboxChecked(), DynamicControlsData.IS_CHECKBOX_INITIALLY_CHECKED, "The initial state of the checkbox should be unchecked");
        assertEquals(dynamicControlsPage.isRemoveBtnDisplayed(DynamicControlsData.REMOVE_BUTTON_TITLE), true,  String.format("The button title '%s' should be displayed", DynamicControlsData.REMOVE_BUTTON_TITLE));

        dynamicControlsPage.changeCheckboxState();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The checkbox state should became checked");

        dynamicControlsPage.clickOnRemoveButton();
        verificationAfterRemoveBtnClick();

        dynamicControlsPage.clickOnAddButton();
        verificationAfterAddBtnClick();

        dynamicControlsPage.refreshPage();
        assertEquals(dynamicControlsPage.isCheckboxWithTitleDisplayed(DynamicControlsData.CHECKBOX_TITLE), true, "The checkbox should be displayed");
        assertEquals(dynamicControlsPage.isCheckboxChecked(), DynamicControlsData.IS_CHECKBOX_INITIALLY_CHECKED, "The initial state of the checkbox should be unchecked");
        assertEquals(dynamicControlsPage.isRemoveBtnDisplayed(DynamicControlsData.REMOVE_BUTTON_TITLE), true,  String.format("The button title '%s' should be displayed", DynamicControlsData.REMOVE_BUTTON_TITLE));
    }

    @Test
    public void TC44VerifyInputFieldSectionStateAfterRefresh() {
        dynamicControlsPage.clickOnEnableButton();
        verificationAfterEnableButtonClick();

        dynamicControlsPage.refreshPage();
        assertEquals(dynamicControlsPage.isInputEnabled(), DynamicControlsData.IS_INPUT_INITIALLY_ENABLED, "The initial state of the input field should be disabled.");
        assertEquals(dynamicControlsPage.isEnableBtnDisplayed(DynamicControlsData.ENABLE_BUTTON_TITLE), true, String.format("The button '%s' should be displayed", DynamicControlsData.ENABLE_BUTTON_TITLE));

        dynamicControlsPage.clickOnEnableButton();
        verificationAfterEnableButtonClick();
        dynamicControlsPage.enterValueIntoInputField(DynamicControlsData.INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS);
        assertEquals(dynamicControlsPage.getEnteredValueOfInputField(), DynamicControlsData.INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS, String.format("The entered text '%s' should be displayed into the input field", DynamicControlsData.INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS));

        dynamicControlsPage.clickOnDisableButton();
        verificationAfterDisableButtonClick();
        assertEquals(dynamicControlsPage.getEnteredValueOfInputField(), DynamicControlsData.INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS, String.format("The entered text '%s' should be displayed into the input field", DynamicControlsData.INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS));

        dynamicControlsPage.refreshPage();
        assertEquals(dynamicControlsPage.isInputEnabled(), DynamicControlsData.IS_INPUT_INITIALLY_ENABLED, "The initial state of the input field should be disabled.");
        assertEquals(dynamicControlsPage.isEnableBtnDisplayed(DynamicControlsData.ENABLE_BUTTON_TITLE), true, String.format("The button '%s' should be displayed", DynamicControlsData.ENABLE_BUTTON_TITLE));
    }

    @Test
    public void TC45NavigateSelectAndChangeCheckboxSectionStateUsingKeyboard() {
        dynamicControlsPage.focusCheckbox();
        assertEquals(dynamicControlsPage.isCheckboxFocused(), true, "The checkbox should be focused");
        dynamicControlsPage.pressSpaceOnCheckbox();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The Checkbox should be checked");
        dynamicControlsPage.focusRemoveBtn();
        assertEquals(dynamicControlsPage.isRemoveBtnFocused(), true,  String.format("The %s button should be focused", DynamicControlsData.REMOVE_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnRemoveBtn();
        verificationAfterRemoveBtnClick();
        dynamicControlsPage.focusAddBtn();
        assertEquals(dynamicControlsPage.isAddBtnFocused(), true,  String.format("The %s button should be focused", DynamicControlsData.ADD_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnAddBtn();
        verificationAfterAddBtnClick();
        logger.info("Step 7");
        dynamicControlsPage.focusCheckbox();
        assertEquals(dynamicControlsPage.isCheckboxFocused(), true, "The checkbox should be focused");
        dynamicControlsPage.pressSpaceOnCheckbox();
        assertEquals(dynamicControlsPage.isCheckboxChecked(), true, "The Checkbox should be checked");
        logger.info("Step 8");
        dynamicControlsPage.focusRemoveBtn();
        assertEquals(dynamicControlsPage.isRemoveBtnFocused(), true,  String.format("The %s button should be focused", DynamicControlsData.REMOVE_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnRemoveBtn();
        verificationAfterRemoveBtnClick();
        logger.info("Step 9");
        dynamicControlsPage.focusAddBtn();
        assertEquals(dynamicControlsPage.isAddBtnFocused(), true,  String.format("The %s button should be focused", DynamicControlsData.ADD_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnAddBtn();
        verificationAfterAddBtnClick();
    }

    @Test
    public void TC46NavigateSelectAndChangeInputFieldSectionStateUsingKeyboard() {
        dynamicControlsPage.focusEnableBtn();
        assertEquals(dynamicControlsPage.isAEnableBtnFocused(), true, String.format("The %s button should be focused", DynamicControlsData.ENABLE_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnEnableBtn();
        verificationAfterEnableButtonClick();
        dynamicControlsPage.focusInputField();
        assertEquals(dynamicControlsPage.isInputFieldFocused(), true, "The input field should be focused");
        dynamicControlsPage.enterValueIntoInputField(DynamicControlsData.INPUT_TEXT_SPECIAL_CHAR_AT_START);
        assertEquals(dynamicControlsPage.getEnteredValueOfInputField(), DynamicControlsData.INPUT_TEXT_SPECIAL_CHAR_AT_START, String.format("The entered value %s should be displayed into the input field", DynamicControlsData.INPUT_TEXT_SPECIAL_CHAR_AT_START));
        dynamicControlsPage.focusDisableBtn();
        assertEquals(dynamicControlsPage.isDisableBtnFocused(), true, String.format("The %s button should be focused", DynamicControlsData.DISABLE_BUTTON_TITLE));
        dynamicControlsPage.pressEnterOnDisableBtn();
        verificationAfterDisableButtonClick();
    }


}
