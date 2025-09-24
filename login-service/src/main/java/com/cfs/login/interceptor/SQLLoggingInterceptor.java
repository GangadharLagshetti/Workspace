package com.cfs.login.interceptor;

import org.hibernate.resource.jdbc.spi.StatementInspector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class SQLLoggingInterceptor implements StatementInspector {

    private static final Logger LOGGER = LoggerFactory.getLogger(SQLLoggingInterceptor.class);

    @Override
    public String inspect(String sql) {
        String formattedSql = formatSql(sql);
        LOGGER.info("Executed SQL: {}", formattedSql);
        return sql;
    }

    private String formatSql(String sql) {
        // Replace parameters '?' with actual values (This would require tracking bindings separately)
        // Example regex to replace '?' with dummy values for demonstration
        Pattern pattern = Pattern.compile("\\?");
        Matcher matcher = pattern.matcher(sql);
        StringBuffer formattedSql = new StringBuffer();
        int paramIndex = 1; // Track parameter index
        while (matcher.find()) {
            matcher.appendReplacement(formattedSql, "'param" + paramIndex++ + "'");
        }
        matcher.appendTail(formattedSql);
        return formattedSql.toString();
    }
}
