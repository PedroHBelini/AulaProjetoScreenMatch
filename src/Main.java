import br.com.pedro.screenmatch.calculator.RecommendationFilter;
import br.com.pedro.screenmatch.calculator.TimeCalculator;
import br.com.pedro.screenmatch.models.Episodes;
import br.com.pedro.screenmatch.models.Movie;
import br.com.pedro.screenmatch.models.Series;

public class Main {
    public static void main(String[] args) {
        Movie myMovie = new Movie();
        myMovie.setName("Star Wars IV - Uma nova esperaça");
        myMovie.setReleaseYear(1977);
        myMovie.setLenghtInMinutes(121);

        Movie myMovie2 = new Movie();
        myMovie2.setName("Star Wars V - O império contra-ataca");
        myMovie2.setReleaseYear(1979);
        myMovie2.setLenghtInMinutes(136);

        myMovie.showInfo();
        myMovie.ratingTitles(8);
        myMovie.ratingTitles(5);
        myMovie.ratingTitles(10);
        System.out.println("Total de avaliações: " + myMovie.obtainRatingsQuantity());
        System.out.println(myMovie.obtainTitleAverage());

        Series lost = new Series();
        lost.setName("Lost");
        lost.setReleaseYear(2000);
        lost.showInfo();
        lost.setSeasons(10);
        lost.setEpisodesBySeason(10);
        lost.setMinutesByEpisode(50);
        System.out.println("Quanto tempo para maratonar " + lost.getName() + "?: " + lost.getLenghtInMinutes());

        TimeCalculator calculator = new TimeCalculator();
        calculator.include(myMovie);
        calculator.include(myMovie2);
        calculator.include(lost);
        System.out.println(calculator.getTotalTime());

        RecommendationFilter recommendationFilter = new RecommendationFilter();
        recommendationFilter.filter(myMovie);

        Episodes episodes = new Episodes();
        episodes.setNumber(01);
        episodes.setSerie(String.valueOf(lost));
        episodes.setTotalViews(300);
        recommendationFilter.filter(episodes);
    }
}