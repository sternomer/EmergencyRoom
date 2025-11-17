public enum Urgency {
    CRITICAL(5, "Critical condition"),
    HIGH(4, "High urgency"),
    MEDIUM(3, "Medium urgency"),
    LOW(2, "Low urgency"),
    MINOR(1, "Minor issue");

    private final int score;
    private final String description;

    Urgency(int score, String description) {
        this.score = score;
        this.description = description;
    }

    public int getScore() {
        return score;
    }

    public String getDescription() {
        return description;
    }

    public static Urgency fromScore(int score) {
        if (score >= 5) return CRITICAL;
        if (score == 4) return HIGH;
        if (score == 3) return MEDIUM;
        if (score == 2) return LOW;
        return MINOR;
    }
}
