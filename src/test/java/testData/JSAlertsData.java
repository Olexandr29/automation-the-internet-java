package testData;

import config.Config;

public class JSAlertsData {
    private JSAlertsData() {

    }

    public static final String
        JAVASCRIPT_ALERTS_URL = Config.BASE_URL + "javascript_alerts",
        HEADER = "The Internet powered by Sauce Labs",
        HEADER_BEFORE_PART = "The Internet",
        HEADER_AFTER_PART = "powered by Sauce Labs",
        H3_HEADING = "JavaScript Alerts",
        PARAGRAPH = "Here are some examples of different JavaScript alerts which can be troublesome for automation",
        ALERT_BUTTON = "Click for JS Alert",
        CONFIRM_BUTTON = "Click for JS Confirm",
        PROMPT_BUTTON = "Click for JS Prompt",
        H4_HEADING = "Result:",
        POPUP_ALERT_TEXT = "I am a JS Alert",
        POPUP_CONFIRM_TEXT = "I am a JS Confirm",
        POPUP_PROMPT_TEXT = "I am a JS prompt",
        ALERT_RESULT_MSG = "You successfully clicked an alert",
        CONFIRM_POSITIVE_RESULT_MSG = "You clicked: Ok",
        CONFIRM_NEGATIVE_MSG = "You clicked: Cancel",
        INPUT_TEXT_MIXED_CASE = "Hello",
        INPUT_NUMBERS = "123",
        INPUT_TEXT_SPECIAL_CHAR_AT_START = "$And40",
        PART_OR_PROMPT_RESULT_MSG = "You entered:",
        PROMPT_RESULT_NULL = "You entered: null";




    public static final int
        BUTTONS_AMOUNT = 3;


}
