package testData;
import config.Config;

public class DynamicControlsData {

    private DynamicControlsData () {

    }

    public static final String
        DYNAMIC_CONTROLS_URL = Config.BASE_URL + "dynamic_controls",
        HEADER = "Dynamic Controls",
        PARAGRAPH = "This example demonstrates when elements (e.g., checkbox, input field, etc.) are changed asynchronously.",
        CHECKBOX_SUBHEADER = "Remove/add",
        CHECKBOX_TITLE = "A checkbox",
        REMOVE_BUTTON_TITLE = "Remove",
        MESSAGE_AFTER_REMOVE = "It's gone!",
        MESSAGE_AFTER_ADD = "It's back!",
        ADD_BUTTON_TITLE = "Add",
        INPUT_SUBHEADER = "Enable/disable",
        ENABLE_BUTTON_TITLE = "Enable",
        DISABLE_BUTTON_TITLE = "Disable",
        MESSAGE_AFTER_ENABLE = "It's enabled!",
        MESSAGE_AFTER_DISABLE = "It's disabled!",
        FOOTER = "Powered by Elemental Selenium and Sauce Labs",
        SELENIUM_LINK_TITLE = "Elemental Selenium",
        SAUCE_LABS_LINK_TITLE = "Sauce Labs",
        LOADING_TEXT = "Wait for it...",
        INPUT_TEXT_MIXED_CASE = "Hello",
        INPUT_TEXT_ALPHANUMERIC_SPECIAL_CHARS = "Input123$",
        INPUT_TEXT_SPECIAL_CHAR_AT_START = "$And40";

    public static final boolean
            IS_CHECKBOX_INITIALLY_CHECKED = false,
            IS_INPUT_INITIALLY_ENABLED = false;

}
