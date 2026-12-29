package testData;

import config.Config;
import org.testng.annotations.DataProvider;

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
        INITIAL_RESULT_MESSAGE = "",
        POPUP_ALERT_TEXT = "I am a JS Alert",
        POPUP_CONFIRM_TEXT = "I am a JS Confirm",
        POPUP_PROMPT_TEXT = "I am a JS prompt",
        ALERT_RESULT_MSG = "You successfully clicked an alert",
        CONFIRM_POSITIVE_RESULT_MSG = "You clicked: Ok",
        CONFIRM_NEGATIVE_MSG = "You clicked: Cancel",
        INPUT_TEXT_MIXED_CASE = "Hello",
        INPUT_NUMBERS = "123",
        PART_OR_PROMPT_RESULT_MSG = "You entered:",
        PROMPT_RESULT_NULL = "You entered: null";


    public static final int
        BUTTONS_AMOUNT = 3;


    public static final Object[][] PROMPT_INPUT_VALUES = {
        {"", "TC53 - Verify JS Prompt input field with Empty input"},
        {"   ", "TC54 - Verify JS Prompt input field with Whitespace only"},
        {"  Hello", "TC55 - Verify JS Prompt input field with Leading spaces"}, {"Hello  ", "TC56 - Verify JS Prompt input field with Trailing spaces"},
        {"1234567890", "TC57 - Verify JS Prompt input field with Numbers"},
        {"!@#$%^&*()_+", "TC58 - Verify JS Prompt input field with Special characters"},
        {"Hello World", "TC59 - Verify JS Prompt input field with Latin characters"},
        {"Привіт, всім!", "TC60 - Verify JS Prompt input field with Cyrillic characters"},
        {"Test123! Привіт", "TC61 - Verify JS Prompt input field with Mixed characters"},
        {"a", "TC62 - Verify JS Prompt input field with Short input"},
        {"A".repeat(100), "TC63 - Verify JS Prompt input field with Long input"},
        {"<script>alert('xss')</script>", "TC64 - Verify JS Prompt input field with XSS payload"}
    };

    @DataProvider(name = "Prompt input values")
    public static Object[][] getPromptInputValues() {
        return PROMPT_INPUT_VALUES;
    }



}
