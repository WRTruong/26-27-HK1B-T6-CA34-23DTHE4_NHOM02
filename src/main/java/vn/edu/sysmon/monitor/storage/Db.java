package vn.edu.sysmon.monitor.storage;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class Db {

    private final Properties props = new Properties();

    public Db(Path file) throws IOException {
        try (Reader reader = Files.newBufferedReader(file)) {
            props.load(reader);
        }

        for (String key : new String[]{"url", "user", "password"}) {
            String value = props.getProperty(key);

            if (value == null || value.isBlank()) {
                throw new IOException("Thieu cau hinh " + key);
            }
        }
    }

    public Connection open() throws SQLException {
        DriverManager.setLoginTimeout(5);

        return DriverManager.getConnection(
                props.getProperty("url"),
                props.getProperty("user"),
                props.getProperty("password")
        );
    }
}