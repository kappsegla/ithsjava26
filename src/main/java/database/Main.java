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
            String actorName = IO.readln("Which actor do you want to see? ");
            String sql = "select actor_id, first_name, last_name from actor where first_name = ?";

            try (PreparedStatement statement = conn.prepareStatement(sql)) {
                statement.setString(1, actorName);
                try (var result = statement.executeQuery()) {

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
            }
            //insert new actor
            insertActor(conn);


        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void insertActor(Connection conn) throws SQLException {
        var prevAutoCommitStatus = conn.getAutoCommit();
        conn.setAutoCommit(false);  //Handle transactions manually

        String first_name = IO.readln("First name of new actor: ");
        String last_name = IO.readln("Last name of new actor: ");
        String sql = "insert into actor(first_name, last_name) value(?,?)";
        try (var statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, first_name);
            statement.setString(2, last_name);
            int count = statement.executeUpdate();
            conn.commit();
            System.out.println("Inserted " + count + " row(s).");

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next())
                    System.out.println("Generated actor_id: " + keys.getInt(1));
            }
        } catch (SQLException e) {
            conn.rollback();
        } finally {
            conn.setAutoCommit(prevAutoCommitStatus);
        }
    }
}

record Actor(int id, String firstName, String lastName) {
}
