package testData;
import config.Config;

public class CheckboxData {

    private CheckboxData() {

    }

    public static final String
            CHECKBOX_PAGE_URL = Config.BASE_URL +  "checkboxes",
            CHECKBOX_1 = "checkbox 1",
            CHECKBOX_2 = "checkbox 2";

    public static final boolean
            CHECKBOX_1_DEFAULT_CHECKED_STATE = false,
            CHECKBOX_2_DEFAULT_CHECKED_STATE = true;

}
