package software.ulpgc.kata7.app.mangkwan;


import io.javalin.Javalin;
import software.ulpgc.kata7.app.DatabaseStore;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection connection = DriverManager.getConnection("jdbc:sqlite:movies.db");
        DatabaseStore store = new DatabaseStore(connection);
        HistogramController controller = new HistogramController(store);
        Javalin app = Javalin.create();
        app.start(8080);
        app.get("/histogram", controller::handle);
    }
}

