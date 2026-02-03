package dashboard;

import model.Driver;
import rating.RatingService;

import java.util.Comparator;
import java.util.List;

public class RatingRankingStrategy implements DriverRankingStrategy {

    private final RatingService ratingService;

    public RatingRankingStrategy(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @Override
    public List<Driver> rank(List<Driver> drivers) {
        return drivers.stream()
                .sorted(Comparator.comparingDouble(
                        (Driver d) -> ratingService.getAverageRating(d.getId())
                ).reversed())
                .toList();
    }
}

