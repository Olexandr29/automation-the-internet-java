package testData;
import config.Config;

public class BrokenImagesData {

    private BrokenImagesData() {

    }

    public static final String
        BROKEN_IMAGES_URL = Config.BASE_URL + "broken_images",
        HEADER = "Broken Images",
        FOOTER = "Powered by Elemental Selenium",
        LINK = "Elemental Selenium";


    public static final int
        IMAGES_AMOUNT = 3;

}
