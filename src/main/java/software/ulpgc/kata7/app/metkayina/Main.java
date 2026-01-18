package software.ulpgc.kata7.app.metkayina;


import software.ulpgc.kata7.app.*;
import software.ulpgc.kata7.arquitecture.io.Store;
import software.ulpgc.kata7.arquitecture.model.Movie;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.stream.Stream;

public class Main {
    private static final String url = "https://datasets.imdbws.com/title.basics.tsv.gz";
    private static final String database = "movies.db";

    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:" + database)) {
            connection.setAutoCommit(false);
            Desktop.with(moviesIn(connection))
                    .display()
                    .setVisible(true);
        }
    }

    private static Store moviesIn(Connection connection) throws SQLException {
        if (isDatabaseEmpty()) importMoviesInto(connection);
        return new DatabaseStore(connection);
    }

    private static boolean isDatabaseEmpty() {
        return new File(database).length() == 0;
    }

    private static void importMoviesInto(Connection connection) throws SQLException {
        Stream<Movie> movies = new RemoteStore(url, MovieDeserializer::fromTsv).movies();
        new DatabaseRecorder(connection).record(movies);
    }
}


