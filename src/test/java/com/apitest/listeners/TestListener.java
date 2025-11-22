package com.apitest.listeners;

import com.apitest.config.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.time.Duration;
import java.time.Instant;

public class TestListener implements ITestListener {
    private static final Logger logger = LogManager.getLogger(TestListener.class);
    private Instant startTime;

    @Override
    public void onStart(ITestContext context) {
        startTime = Instant.now();
        logger.info("╔═══════════════════════════════════════════════════════════════╗");
        logger.info("║           TEST SUITE EXECUTION STARTED                         ║");
        logger.info("╚═══════════════════════════════════════════════════════════════╝");
        logger.info("Test Suite: " + context.getName());
        logger.info("Environment: " + ConfigReader.getEnvironment());
        logger.info("Base URL: " + ConfigReader.getBaseUrl());
        logger.info("Start Time: " + startTime);
        logger.info("═══════════════════════════════════════════════════════════════");
    }

    @Override
    public void onFinish(ITestContext context) {
        Instant endTime = Instant.now();
        Duration duration = Duration.between(startTime, endTime);
        
        logger.info("═══════════════════════════════════════════════════════════════");
        logger.info("╔═══════════════════════════════════════════════════════════════╗");
        logger.info("║           TEST SUITE EXECUTION COMPLETED                       ║");
        logger.info("╚═══════════════════════════════════════════════════════════════╝");
        logger.info("Test Suite: " + context.getName());
        logger.info("Total Tests: " + context.getAllTestMethods().length);
        logger.info("Passed: " + context.getPassedTests().size());
        logger.info("Failed: " + context.getFailedTests().size());
        logger.info("Skipped: " + context.getSkippedTests().size());
        logger.info("Duration: " + duration.toMinutes() + " minutes " + (duration.toSecondsPart()) + " seconds");
        logger.info("═══════════════════════════════════════════════════════════════");
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("▶ Starting Test: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✓ Test PASSED: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("✗ Test FAILED: " + result.getMethod().getMethodName());
        logger.error("Failure Reason: " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⊘ Test SKIPPED: " + result.getMethod().getMethodName());
    }
}
