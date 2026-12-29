package tests;

import assertions.FooterAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import listeners.RetryAnalyzer;
import org.openqa.selenium.Alert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.JavaScriptAlertsPage;
import testData.JSAlertsData;
import static config.Config.BASE_URL;
import static org.testng.Assert.*;

@Test(groups = {"regression"})
@Feature("JavaScript Alerts")
public class JavaScriptAlertsTest extends BaseTest {

    private JavaScriptAlertsPage javaScriptAlertsPage;
    private final FooterAssertions footerAssertions = new FooterAssertions();

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void openJavaScriptAlertPage() {
        javaScriptAlertsPage = homePage.openJavaScriptAlertPage();
    }

    @Test(groups = {"smoke"})
    public void TC47VerifyJavaScriptAlertsInitialPageContent() {
        assertEquals(driver.getCurrentUrl(), JSAlertsData.JAVASCRIPT_ALERTS_URL, "The URL is wrong");
        assertEquals(javaScriptAlertsPage.isPageLoaded(), true, "The JavaScript Alerts page should be loaded successfully and the document readyState should be complete");
        assertEquals(javaScriptAlertsPage.isCorrectHeaderDisplayed(JSAlertsData.HEADER), true, "The header is not correctly displayed");
        Allure.step("Observe the page header consists of the link and the text");
        assertEquals(javaScriptAlertsPage.isHeaderLinkCorrect(JSAlertsData.HEADER_BEFORE_PART, BASE_URL), true, "The header link is not correct");
        assertEquals(javaScriptAlertsPage.isHeaderTextCorrect(JSAlertsData.HEADER_AFTER_PART), true, "The header text is not correct");
        assertEquals(javaScriptAlertsPage.isCorrectH3HeadingDisplayed(JSAlertsData.H3_HEADING), true, "The h3 heading is not correctly displayed");
        assertEquals(javaScriptAlertsPage.isCorrectParagraphDisplayed(JSAlertsData.PARAGRAPH), true, "The paragraph is not correctly displayed");
        assertEquals(javaScriptAlertsPage.getButtonsAmount(), JSAlertsData.BUTTONS_AMOUNT, "The button amount is wrong");
        assertEquals(javaScriptAlertsPage.isCorrectAlertButtonDisplayed(JSAlertsData.ALERT_BUTTON), true, "The alert button is not correctly displayed");
        assertEquals(javaScriptAlertsPage.isCorrectConfirmButtonDisplayed(JSAlertsData.CONFIRM_BUTTON), true, "The confirm button is not correctly displayed");
        assertEquals(javaScriptAlertsPage.isCorrectPromptButtonDisplayed(JSAlertsData.PROMPT_BUTTON), true, "The prompt button is not correctly displayed");
        assertEquals(javaScriptAlertsPage.isCorrectH4HeadingDisplayed(JSAlertsData.H4_HEADING), true, "The h4 heading is not correctly displayed");
        footerAssertions.generalFooterAssertions(javaScriptAlertsPage.getFooter());
    }

    @Test(groups = {"smoke"})
    public void TC48VerifyJSAlert() {
        javaScriptAlertsPage.clickOnJavaScriptAlert();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert alert = driver.switchTo().alert();
        assertEquals(alert.getText(), JSAlertsData.POPUP_ALERT_TEXT, "The alert pop-up text is not correctly displayed");
        Allure.step("Click on the OK button");
        alert.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.ALERT_RESULT_MSG, "The result message for alert is not correctly displayed");
    }

    @Test(groups = {"smoke"})
    public void TC49VerifyJSConfirm() {
        javaScriptAlertsPage.clickOnJavaScriptConfirm();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert confirm = driver.switchTo().alert();
        assertEquals(confirm.getText(), JSAlertsData.POPUP_CONFIRM_TEXT, "The confirm pop-up text is not correctly displayed");
        Allure.step("Click on the OK button");
        confirm.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.CONFIRM_POSITIVE_RESULT_MSG, "The result message for confirm is not correctly displayed");
        javaScriptAlertsPage.clickOnJavaScriptConfirm();
        javaScriptAlertsPage.waitUntilPopupOpened();
        assertEquals(confirm.getText(), JSAlertsData.POPUP_CONFIRM_TEXT, "The confirm pop-up text is not correctly displayed");
        Allure.step("Click on the Cancel button");
        confirm.dismiss();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.CONFIRM_NEGATIVE_MSG, "The result message for confirm is not correctly displayed");
    }

    @Test(groups = {"smoke"})
    public void TC50VerifyJSPrompt() {
        javaScriptAlertsPage.clickOnJavaScriptPrompt();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert prompt = driver.switchTo().alert();
        assertEquals(prompt.getText(), JSAlertsData.POPUP_PROMPT_TEXT, "The prompt pop-up text is not correctly displayed");
        Allure.step("Enter value into the Input field");
        prompt.sendKeys(JSAlertsData.INPUT_TEXT_MIXED_CASE);
        Allure.step("Click on the OK button");
        prompt.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.PART_OR_PROMPT_RESULT_MSG + " " + JSAlertsData.INPUT_TEXT_MIXED_CASE, "The result message for prompt is not correctly displayed");
        javaScriptAlertsPage.clickOnJavaScriptPrompt();
        javaScriptAlertsPage.waitUntilPopupOpened();
        assertEquals(prompt.getText(), JSAlertsData.POPUP_PROMPT_TEXT, "The prompt pop-up text is not correctly displayed");
        Allure.step("Click on the Cancel button");
        prompt.dismiss();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.PROMPT_RESULT_NULL, "The result message for prompt is not correctly displayed");
    }

    @Test
    public void TC51VerifyInitialPageContentAfterRefresh() {
        javaScriptAlertsPage.clickOnJavaScriptAlert();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert alert = driver.switchTo().alert();
        assertEquals(alert.getText(), JSAlertsData.POPUP_ALERT_TEXT, "The alert pop-up text is not correctly displayed");
        Allure.step("Click on the Cancel button");
        alert.dismiss();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.ALERT_RESULT_MSG, "The alert result message is wrong");
        javaScriptAlertsPage.refreshPage();
        assertEquals(javaScriptAlertsPage.getInitialResultText(), JSAlertsData.INITIAL_RESULT_MESSAGE, "The alert result message is wrong");

        javaScriptAlertsPage.clickOnJavaScriptConfirm();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert confirm = driver.switchTo().alert();
        assertEquals(confirm.getText(), JSAlertsData.POPUP_CONFIRM_TEXT, "The confirm pop-up text is not correctly displayed");
        Allure.step("Click on the OK button");
        confirm.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.CONFIRM_POSITIVE_RESULT_MSG, "The result message for confirm is not correctly displayed");
        javaScriptAlertsPage.refreshPage();
        assertEquals(javaScriptAlertsPage.getInitialResultText(), JSAlertsData.INITIAL_RESULT_MESSAGE, "The alert result message is wrong");

        javaScriptAlertsPage.clickOnJavaScriptPrompt();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert prompt = driver.switchTo().alert();
        assertEquals(prompt.getText(), JSAlertsData.POPUP_PROMPT_TEXT, "The prompt pop-up text is not correctly displayed");
        Allure.step("Enter value into the Input field");
        prompt.sendKeys(JSAlertsData.INPUT_NUMBERS);
        Allure.step("Click on the OK button");
        prompt.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.PART_OR_PROMPT_RESULT_MSG + " " + JSAlertsData.INPUT_NUMBERS, "The result message for prompt is not correctly displayed");
        javaScriptAlertsPage.refreshPage();
        assertEquals(javaScriptAlertsPage.getInitialResultText(), JSAlertsData.INITIAL_RESULT_MESSAGE, "The alert result message is wrong");
 }

    @Test
    public void TC52VerifyThePossibillityUsingKeyboard() {
        Allure.step("Focus the Alert button");
        javaScriptAlertsPage.focusAlertBtn();
        assertEquals(javaScriptAlertsPage.isAlertBtnFocused(), true, "The alert button is not focused");

        javaScriptAlertsPage.pressEnterOnAlertBtn();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert alert = driver.switchTo().alert();
        assertEquals(alert.getText(), JSAlertsData.POPUP_ALERT_TEXT, "The alert pop-up text is not correctly displayed");

        Allure.step("Click on the OK button");
        alert.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.ALERT_RESULT_MSG, "The result message for alert is not correctly displayed");

        Allure.step("Focus the Confirm button");
        javaScriptAlertsPage.focusConfirmBtn();
        assertEquals(javaScriptAlertsPage.isConfirmBtnFocused(), true, "The confirm button is not focused");

        javaScriptAlertsPage.pressSpaceOnConfirmBtn();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert confirm = driver.switchTo().alert();
        assertEquals(confirm.getText(), JSAlertsData.POPUP_CONFIRM_TEXT, "The confirm pop-up text is not correctly displayed");

        Allure.step("Click on the OK button");
        confirm.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.CONFIRM_POSITIVE_RESULT_MSG, "The result message for confirm is not correctly displayed");

        Allure.step("Focus the Prompt button");
        javaScriptAlertsPage.focusPromptButton();
        assertEquals(javaScriptAlertsPage.isPromptBtnFocused(), true, "The prompt button is not focused");

        javaScriptAlertsPage.pressEnterOnPromptBtn();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert prompt = driver.switchTo().alert();
        assertEquals(prompt.getText(), JSAlertsData.POPUP_PROMPT_TEXT, "The prompt pop-up text is not correctly displayed");

        Allure.step("Click on the Cancel button");
        prompt.dismiss();
        assertEquals(javaScriptAlertsPage.getResultMessage(), JSAlertsData.PROMPT_RESULT_NULL, "The result message for prompt is not correctly displayed");
    }

    @Test(dataProvider = "Prompt input values", dataProviderClass = JSAlertsData.class, groups = {"smoke"})
        public void verifyJSPromptInputFieldWithDifferentInputValues(String inputValue, String testTitle) {
        Allure.parameter("Test Case", testTitle);

        javaScriptAlertsPage.clickOnJavaScriptPrompt();
        javaScriptAlertsPage.waitUntilPopupOpened();
        Alert prompt = driver.switchTo().alert();
        assertEquals(prompt.getText(), JSAlertsData.POPUP_PROMPT_TEXT, "The prompt pop-up text is wrong");

        Allure.step("Enter value into the Input field");
        prompt.sendKeys(inputValue);
        Allure.step("Click on the OK button");
        prompt.accept();
        assertEquals(javaScriptAlertsPage.getResultMessage(),
                JSAlertsData.PART_OR_PROMPT_RESULT_MSG + " " + inputValue,
                "The result message for prompt is not correctly displayed");
    }


}
