package software.ulpgc.kata7.app.mangkwan;

import software.ulpgc.kata7.arquitecture.io.Store;
import software.ulpgc.kata7.arquitecture.model.Movie;

import io.javalin.http.Context;
import java.util.function.Function;
import java.util.stream.Stream;

public class HistogramController {
    private final Store store;
    private final HistogramAdapter adapter = new HistogramAdapter();

    public HistogramController(Store store) {
        this.store = store;
    }

    public void handle(Context context) {
        String field = context.queryParam("field");
        Function<Movie, Integer> binarize;

        switch (field) {
            case "duration" -> binarize = Movie::duration;
            case "year" -> binarize = Movie::year;
            default -> {
                context.status(400).result("Campo no soportado" + field);
                return;
            }

        }

        try (Stream<Movie> movies = movies()) {
            var json = adapter.buildJson(movies, field, binarize);
            context.json(json);
        }
    }

    private Stream<Movie> movies() {
        return store.movies().filter(m -> m.year() >= 1900).filter(m -> m.year() <= 2025);
    }
}
