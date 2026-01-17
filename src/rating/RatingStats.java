package machineCode.Flipkart.peer_to_peer_delivery.rating;


public class RatingStats {

    private int totalRatings;
    private int sum;

    public synchronized void addRating(int rating) {
        totalRatings++;
        sum += rating;
    }

    public synchronized double average() {
        return totalRatings == 0 ? 0.0 : (double) sum / totalRatings;
    }

    public synchronized int count() {
        return totalRatings;
    }
}
