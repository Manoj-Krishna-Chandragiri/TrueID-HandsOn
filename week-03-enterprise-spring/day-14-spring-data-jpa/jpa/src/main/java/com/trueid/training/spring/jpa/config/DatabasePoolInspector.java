package com.trueid.training.spring.jpa.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

@Component
public class DatabasePoolInspector {
    private final DataSource dataSource;

    public DatabasePoolInspector(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public String poolStatus() {
        if (dataSource instanceof HikariDataSource hikari) {
            return "active=" + hikari.getHikariPoolMXBean().getActiveConnections()
                    + ", idle=" + hikari.getHikariPoolMXBean().getIdleConnections()
                    + ", total=" + hikari.getHikariPoolMXBean().getTotalConnections();
        }
        return "Configured DataSource is not HikariCP";
    }
}
