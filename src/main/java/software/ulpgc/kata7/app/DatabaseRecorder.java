package software.ulpgc.kata7.app;

import software.ulpgc.kata7.arquitecture.io.Recorder;
import software.ulpgc.kata7.arquitecture.model.Movie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.stream.Stream;

public class DatabaseRecorder implements Recorder {
    private final Connection connection;
    private final PreparedStatement preparedStatement;

    public DatabaseRecorder(Connection connection) throws SQLException {
        this.connection = connection;
        this.createTableIfNotExists();
        this.preparedStatement = connection.prepareStatement("INSERT INTO movies (title, duration, year) VALUES (?, ?, ?)");
    }

    private void createTableIfNotExists() throws SQLException {
        connection.createStatement().execute("CREATE TABLE IF NOT EXISTS movies (title TEXT, duration INTEGER, year INTEGER)");
    }

    @Override
    public void record(Stream<Movie> movies) {
        try {
            movies.forEach(this::record);
            flushBatch();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void flushBatch() throws SQLException {
        preparedStatement.executeBatch();
        connection.commit();
    }

    private void record(Movie movie) {
        try {
            insert(movie);
            flushBatchIfRequired();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private int count = 0;
    private void flushBatchIfRequired() throws SQLException {
        if (++count % 1000 == 0) preparedStatement.executeBatch();
    }

    private void insert(Movie movie) throws SQLException {
        preparedStatement.setString(1, movie.title());
        preparedStatement.setInt(2, movie.duration());
        preparedStatement.setInt(3, movie.year());
        preparedStatement.addBatch();
    }
}
