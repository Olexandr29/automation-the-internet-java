package tests;

import assertions.FooterAssertions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.JavaScriptAlertsPage;
import testData.JSAlertsData;

import static config.Config.BASE_URL;
import static org.testng.Assert.*;


public class JavaScriptAlertsTest extends BaseTest {

    private JavaScriptAlertsPage javaScriptAlertsPage;
    private final FooterAssertions footerAssertions = new FooterAssertions();

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void openJavaScriptAlertPage() {
        javaScriptAlertsPage = homePage.openJavaScriptAlertPage();
    }

    @Test
    public void TC47VerifyJavaScriptAlertsInitialPageContent() {
        assertEquals(driver.getCurrentUrl(), JSAlertsData.JAVASCRIPT_ALERTS_URL, "The URL is wrong");
        assertEquals(javaScriptAlertsPage.isPageLoaded(), true, "The JavaScript Alerts page should be loaded successfully and the document readyState should be complete");
        assertEquals(javaScriptAlertsPage.isCorrectHeaderDisplayed(JSAlertsData.HEADER), true, "The header is not correctly displayed");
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
}
