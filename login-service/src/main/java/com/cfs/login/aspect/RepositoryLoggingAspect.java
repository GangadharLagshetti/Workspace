package com.cfs.login.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class RepositoryLoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(RepositoryLoggingAspect.class);
    private static final String LOG_FILE_PATH = "D:/SpringBoot/Workspace/logs/repository-queries.log";

    @Pointcut("execution(* com.cfs.login.repository.*.*(..))")
    public void repositoryMethods() {}

    @AfterReturning(pointcut = "repositoryMethods()", returning = "result")
    public void logRepositoryQuery(JoinPoint joinPoint, Object result) {
        // Method name and arguments
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        String params = Arrays.toString(args);

        // Handling null result
        String resultLog = result != null ? result.toString() : "void";

        // Log to console and file
        String logEntry = String.format(
            "[%s] Method: %s | Params: %s | Result: %s",
            LocalDateTime.now(), methodName, params, resultLog
        );

        LOGGER.info(logEntry);
        writeToFile(logEntry);
    }

    private void writeToFile(String logEntry) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE_PATH, true))) {
            writer.write(logEntry);
            writer.newLine();
        } catch (IOException e) {
            LOGGER.error("Failed to write to repository log file", e);
        }
    }
}
