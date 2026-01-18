package software.ulpgc.kata7.app.mangkwan;

import software.ulpgc.kata7.arquitecture.model.Movie;
import software.ulpgc.kata7.arquitecture.tasks.HistogramBuilder;
import software.ulpgc.kata7.arquitecture.viewmodel.Histogram;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class HistogramAdapter {
    public Map<String, Object> buildJson(Stream<Movie> movies, String field, Function<Movie, Integer> binarize) {
        Histogram histogram = HistogramBuilder.with(movies).title("Películas por " + field).x(field).legend("N películas").build(binarize);
        Map<Integer, Integer> data = new HashMap<>();

        for (int bin : histogram) {
            data.put(bin, histogram.count(bin));
        }

        Map<String, Object> json = new HashMap<>();
        json.put("title", histogram.title());
        json.put("x", histogram.x());
        json.put("legend", histogram.legend());
        json.put("data", data);

        return json;
    }
}
