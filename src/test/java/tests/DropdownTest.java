package tests;

import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DropdownPage;
import testData.DropdownData;
import config.Config;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

@Feature("Dropdown")
@Test(groups = {"regression"})
public class DropdownTest extends BaseTest {

    private DropdownPage dropdownPage;

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    @Step("Open the Dropdown page")
    public void openDropdownPage() {
        dropdownPage = homePage.openDropdownPage();
    }

    @Test(groups = {"smoke"})
    public void TC21DropdownDefaultState() {
        assertEquals(driver.getCurrentUrl(), DropdownData.URL_DROPDOWN_PAGE, "The Dropdown page should be opened.");
        assertTrue(dropdownPage.isDropdownVisible(), "The dropdown should be visible.");
        Allure.step("Observe the default selected option");
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_DEFAULT, String.format("The default selected value should be %s", DropdownData.OPTION_DEFAULT));
    }

    @Test(groups = {"smoke"})
    public void TC22VerifyDropdownOptionsDisplayed() {
        assertEquals(dropdownPage.amountOfAvailableDropdownOptions(), DropdownData.AMOUNT_OF_DROPDOWN_OPTIONS, "The dropdown should contain %d items and unexpected options should not be displayed.".formatted(DropdownData.AMOUNT_OF_DROPDOWN_OPTIONS));
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_DEFAULT), String.format("The '%s' should be displayed", DropdownData.OPTION_DEFAULT) );
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_1), String.format("The '%s' should be displayed", DropdownData.OPTION_1));
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_2), String.format("The '%s' should be displayed", DropdownData.OPTION_2));
    }

    @Test(groups = {"smoke"})
    public void TC23SelectOption1() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_1);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
    }

    @Test(groups = {"smoke"})
    public void TC24VerifyOptionRemainsSelectedAfterReopeningAndClosing() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_2);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
        dropdownPage.pressEnter();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
        dropdownPage.pressEscape();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
}

    @Test(groups = {"keyboard"})
    public void TC25ChangeSelectedOptionUsingKeyboardArrowKeys() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_1);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
        dropdownPage.pressArrowDown();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
        dropdownPage.pressArrowUp();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
    }

    @Test(groups = {"keyboard"})
    public void TC26NavigateSelectAndChangeDropdownOptionViaKeyboard() {
        dropdownPage.makeDropdownActive();
        assertTrue(dropdownPage.isDropdownActive(), "The Dropdown should be focused");

        assertEquals(dropdownPage.amountOfAvailableDropdownOptions(), DropdownData.AMOUNT_OF_DROPDOWN_OPTIONS, "The dropdown should contain %d items and unexpected options should not be displayed.".formatted(DropdownData.AMOUNT_OF_DROPDOWN_OPTIONS));
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_DEFAULT), String.format("The '%s' should be displayed", DropdownData.OPTION_DEFAULT) );
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_1), String.format("The '%s' should be displayed", DropdownData.OPTION_1));
        assertTrue(dropdownPage.isSpecificOptionDisplayed(DropdownData.OPTION_2), String.format("The '%s' should be displayed", DropdownData.OPTION_2));

        dropdownPage.pressArrowDown();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
        dropdownPage.pressArrowDown();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
        dropdownPage.pressArrowUp();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
    }

    @Test(groups = {"keyboard"})
    public void TC27VerifyTheArrowUpAndDownOnTheFirstAndLastOptions() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_1);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
        dropdownPage.pressArrowUp();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The selected value should not be changed and the %s should remains selected.", DropdownData.OPTION_1) );
        dropdownPage.selectSpecificOption(DropdownData.OPTION_2);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should became the selected value.", DropdownData.OPTION_2) );
        dropdownPage.pressArrowDown();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The selected value should not be changed and the %s should remains selected.", DropdownData.OPTION_2) );
    }

    @Test(groups = {"smoke"})
    public void TC28VerifyOnlyOneOptionCanBeSelectedAtaTime() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_1);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should became the selected value.", DropdownData.OPTION_1) );
        dropdownPage.selectSpecificOption(DropdownData.OPTION_2);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("Only one option should be selected at a time, and now it should be the %s", DropdownData.OPTION_2) );
    }

    @Test(groups = {"navigation"})
    public void TC29VerifySelectedOptionAfterRefresh() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_1);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_1, String.format("The %s should be selected", DropdownData.OPTION_1));
        dropdownPage.refreshPage();
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_DEFAULT, String.format("The default value %s should be selected", DropdownData.OPTION_DEFAULT));
    }

    @Test(groups = {"navigation"})
    public void TC30VerifyBrowserBackAndForwardNavigationBehaviour() {
        dropdownPage.selectSpecificOption(DropdownData.OPTION_2);
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("The %s should be selected", DropdownData.OPTION_2));
        dropdownPage.navigateBack();
        assertEquals(driver.getCurrentUrl(), Config.BASE_URL, "The Home page should be opened" );
        assertTrue(homePage.isDropdownLinkVisible(), "The Dropdown link should be visible");
        homePage.navigateForward();
        assertEquals(driver.getCurrentUrl(), DropdownData.URL_DROPDOWN_PAGE, "The Dropdown page should be opened");
        assertEquals(dropdownPage.getSelectedDropdownText(), DropdownData.OPTION_2, String.format("- The %s should be displayed as selected", DropdownData.OPTION_2));
    }


}