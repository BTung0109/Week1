package Data;

public class Recommendation {
    public final String label;
    public final int score;
    public final String explanation;

    public Recommendation(String label, int score, String explanation) {
        this.label = label;
        this.score = score;
        this.explanation = explanation;
    }
}
