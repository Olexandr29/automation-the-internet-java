package tests;

import assertions.FooterAssertions;
import components.FooterComponent;
import io.qameta.allure.Feature;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BrokenImagesPage;
import testData.BrokenImagesData;

import static org.testng.Assert.*;
import org.testng.asserts.SoftAssert;
//FooterAssertions
//FooterComponent


@Feature("Broken Images")
@Test(groups = {"smoke"})
public class BrokenImagesTest extends BaseTest {
    private BrokenImagesPage brokenImagesPage;
    private final FooterAssertions footerAssertions = new FooterAssertions();

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void openBrokenImagesPage() {
        brokenImagesPage = homePage.openBrokenImagesPage();
    }

    @Test
    public void TC36VerifyPageContent() {
        assertEquals(driver.getCurrentUrl(), BrokenImagesData.BROKEN_IMAGES_URL, String.format("The %s page URL is wrong", BrokenImagesData.HEADER));
        assertTrue(brokenImagesPage.isBrokenImagesPageLoaded(), String.format("The %s page is not loaded", BrokenImagesData.HEADER));
        assertTrue(brokenImagesPage.isHeaderVisible(), String.format("The '%s' header is not displayed", BrokenImagesData.HEADER));
        assertEquals(brokenImagesPage.getImagesAmount(), BrokenImagesData.IMAGES_AMOUNT, String.format("the amount of Images are not %d", BrokenImagesData.IMAGES_AMOUNT));
        assertTrue(brokenImagesPage.isImageVisible(1), String.format("The Image %d is not displayed on the page", 1));
        assertTrue(brokenImagesPage.isImageVisible(2), String.format("The Image %d is not displayed on the page", 2));
        assertTrue(brokenImagesPage.isImageVisible(3), String.format("The Image %d is not displayed on the page", 3));
        footerAssertions.generalFooterAssertions(brokenImagesPage.getFooter());
    }

    @Test
    public void TC37VerifyImageLoading() {
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(brokenImagesPage.isImageLoadedCorrectly(3), "The third image is broken or not loaded.");
        softAssert.assertFalse(brokenImagesPage.isImageLoadedCorrectly(2), "The second image is broken or not loaded.");
        softAssert.assertFalse(brokenImagesPage.isImageLoadedCorrectly(1), "The first image is broken or not loaded.");
        softAssert.assertAll();
    }


    }