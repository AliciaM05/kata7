package software.ulpgc.kata7.app;

import software.ulpgc.kata7.arquitecture.io.Store;
import software.ulpgc.kata7.arquitecture.model.Movie;

import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.zip.GZIPInputStream;

public class RemoteStore implements Store {
    private final String url;
    private final Function<String, Movie> deserialize;

    public RemoteStore(String url, Function<String, Movie> deserialize) {
        this.url = url;
        this.deserialize = deserialize;
    }

    @Override
    public Stream<Movie> movies() {
        try {
            return moviesIn(new URL(url));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Stream<Movie> moviesIn(URL url) throws IOException {
        return moviesIn(url.openConnection());
    }

    private Stream<Movie> moviesIn(URLConnection connection) throws IOException {
        return moviesIn(this.unzip(connection.getInputStream()));
    }

    private Stream<Movie> moviesIn(InputStream inputStream) {
        return moviesIn(this.toReader(inputStream))
                .onClose(() -> close(inputStream));
    }

    private void close(InputStream inputStream) {
        try {
            inputStream.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private Stream<Movie> moviesIn(BufferedReader reader) {
        return reader.lines().skip(1L).map(this.deserialize);
    }

    private BufferedReader toReader(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    private InputStream unzip(InputStream inputStream) throws IOException {
        return new GZIPInputStream(new BufferedInputStream(inputStream));
    }
}
