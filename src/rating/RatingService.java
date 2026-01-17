package machineCode.Flipkart.peer_to_peer_delivery.rating;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RatingService {

    private final Map<String, RatingStats> ratings = new ConcurrentHashMap<>();

    public void rateDriver(String driverId, int rating) {
        if (rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be 1–5");
        }
        ratings.computeIfAbsent(driverId, d -> new RatingStats())
                .addRating(rating);
    }

    public double getAverageRating(String driverId) {
        return ratings.getOrDefault(driverId, new RatingStats()).average();
    }

    public int getRatingCount(String driverId) {
        return ratings.getOrDefault(driverId, new RatingStats()).count();
    }
}
