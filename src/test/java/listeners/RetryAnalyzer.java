package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private static final int MAX_RETRY_COUNT = 2;
    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        System.out.println("RetryAnalyzer called for: "
                + result.getName());

        if(retryCount < MAX_RETRY_COUNT) {
            retryCount++;
            System.out.println("Retry attempt: " + retryCount);

            return true;
        }
        System.out.println("Maximum retry attempts reached");

        return false;
    }
}
