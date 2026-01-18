package software.ulpgc.kata7.arquitecture.io;

import software.ulpgc.kata7.arquitecture.model.Movie;

import java.util.stream.Stream;

public interface Recorder {
    void record(Stream<Movie> movies);
}
