import java.util.Optional;

public enum Hand {
    ROCK(0, "グー"),
    SCISSORS(1, "チョキ"),
    PAPER(2, "パー");

    private final int number;
    private final String label;

    Hand(int number, String label) {
        this.number = number;
        this.label = label;
    }

    public int getNumber() {
        return number;
    }

    public String getLabel() {
        return label;
    }

    public boolean beats(Hand other) {
        return switch (this) {
            case ROCK -> other == SCISSORS;
            case SCISSORS -> other == PAPER;
            case PAPER -> other == ROCK;
        };
    }

    public static Optional<Hand> fromNumber(int number) {
        for (Hand hand : values()) {
            if (hand.number == number) {
                return Optional.of(hand);
            }
        }
        return Optional.empty();
    }
}
