package database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PoolMain {
    static void main() throws SQLException {
        HikariConfig hikariConfig = new HikariConfig();

        hikariConfig.setJdbcUrl(System.getenv("MYSQL_URL"));
        hikariConfig.setUsername(System.getenv("MYSQL_USER"));
        hikariConfig.setPassword(System.getenv("MYSQL_PASS"));

        hikariConfig.setMaximumPoolSize(10);
        hikariConfig.setMinimumIdle(1);
        hikariConfig.setLeakDetectionThreshold(10000);

        HikariDataSource dataSource =
                new HikariDataSource(hikariConfig);
        final String url = "jdbc:mysql://localhost:3306/sakila";

        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");

        long start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) {
//            Connection c =
//                    DriverManager.getConnection(url, username, password);
            Connection c = dataSource.getConnection();
            String sql = "select actor_id, first_name, last_name from actor limit 10";
            try (PreparedStatement statement = c.prepareStatement(sql)) {
                try (var result = statement.executeQuery()) {
                    while (result.next()) {
                        String name = result.getString("first_name") + result.getString("last_name");
                    }
                }
                c.close();
            }
        }
        System.out.println(System.currentTimeMillis() - start);
    }
}
