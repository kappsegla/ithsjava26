package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static final String url = "jdbc:mysql://localhost:3306/sakila";

    static void main() {
        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");
        List<Actor> actors = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            String sql = "select actor_id, first_name, last_name from actor limit 5";

            try (Statement statement = conn.createStatement();
                 ResultSet result = statement.executeQuery(sql)) {

                while (result.next()) {
                    //Print results one row at a time
                    System.out.println(result.getInt(1) + ": "
                            + result.getString(2) + " "
                            + result.getString(3));

                    //Convert each row into a java object
                    var actor = new Actor(result.getInt("actor_id"),
                            result.getString("first_name"),
                            result.getString("last_name"));
                    actors.add(actor);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

record Actor(int id, String firstName, String lastName) {
}
