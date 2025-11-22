package com.apitest.listeners;

import com.apitest.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RetryAnalyzer implements IRetryAnalyzer {
    private static final Logger logger = LogManager.getLogger(RetryAnalyzer.class);
    private int retryCount = 0;
    private int maxRetryCount;

    public RetryAnalyzer() {
        this.maxRetryCount = ConfigReader.getRetryCount();
    }

    @Override
    public boolean retry(ITestResult result) {
        if (!ConfigReader.isRetryOnFailure()) {
            return false;
        }

        if (retryCount < maxRetryCount) {
            retryCount++;
            logger.warn("Retrying test: " + result.getMethod().getMethodName() + 
                       " - Attempt: " + retryCount + " of " + maxRetryCount);
            return true;
        }
        return false;
    }
}
