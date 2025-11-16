package software.ulpgc.Kata2;

import java.util.List;

public class Main {
    static void main() {
        String url = "https://datasets.imdbws.com/title.basics.tsv.gz";
        List<Movie> list = new RemoteMovieLoader(url, MovieDeserializer::fromTsv).loadAll();
        list.forEach(System.out::println);
    }
}
