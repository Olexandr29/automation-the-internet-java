package assertions;

import components.FooterComponent;
import testData.FooterData;
import static org.testng.Assert.*;

public class FooterAssertions {

    public void generalFooterAssertions(FooterComponent footer) {
        assertEquals(footer.isCorrectFooterDisplayed(FooterData.FOOTER), true, String.format("The correct header '%s' should be displayed", FooterData.FOOTER));
        assertEquals(footer.isCorrectSeleniumLinkDisplayed(FooterData.SELENIUM_LINK_TITLE), true, String.format("The correct link '%s' should be displayed", FooterData.SELENIUM_LINK_TITLE));
        assertEquals(footer.isCorrectSauceLabsLinkDisplayed(FooterData.SAUCE_LABS_LINK_TITLE), true, String.format("The correct link '%s' should be displayed", FooterData.SAUCE_LABS_LINK_TITLE));
    }

}
