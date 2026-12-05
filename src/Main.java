import java.util.Optional;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Main {

    private enum Hand {
        ROCK("グー"),
        SCISSORS("チョキ"),
        PAPER("パー");

        private final String label;

        Hand(String label) {
            this.label = label;
        }

        String label() {
            return label;
        }

        boolean beats(Hand other) {
            return switch (this) {
                case ROCK -> other == SCISSORS;
                case SCISSORS -> other == PAPER;
                case PAPER -> other == ROCK;
            };
        }
    }

    private enum Result {
        DRAW, WIN, LOSE
    }

    private static final Hand[] HANDS = Hand.values();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== じゃんけんゲーム ===");

        while (true) {
            Optional<Hand> input = readPlayerHand(scanner);

            if (input.isEmpty()) {
                System.out.println();
                System.out.println("入力が終了したため、ゲームを終了します。");
                break;
            }

            Hand playerHand = input.get();
            Hand computerHand = HANDS[random.nextInt(HANDS.length)];

            System.out.println("あなたの手: " + playerHand.label());
            System.out.println("コンピュータの手: " + computerHand.label());

            Result result = judge(playerHand, computerHand);
            if (result == Result.WIN) {
                System.out.println("あなたの勝ち！");
                break;
            } else if (result == Result.LOSE) {
                System.out.println("あなたの負け・・・");
                break;
            } else {
                System.out.println("あいこです。もう一度！");
                System.out.println();
            }
        }

        scanner.close();
    }

    private static Optional<Hand> readPlayerHand(Scanner scanner) {
        String prompt = buildPrompt();

        while (true) {
            System.out.print(prompt);

            if (!scanner.hasNextLine()) {
                return Optional.empty();
            }

            Optional<Hand> hand = parseHand(scanner.nextLine().trim());
            if (hand.isPresent()) {
                return hand;
            }

            System.out.println("0～" + (HANDS.length - 1) + "のいずれかの整数を入力してください");
        }
    }

    private static Optional<Hand> parseHand(String input) {
        try {
            int index = Integer.parseInt(input);
            if (index >= 0 && index < HANDS.length) {
                return Optional.of(HANDS[index]);
            }
        } catch (NumberFormatException e) {
            // 無効な入力として扱う
        }
        return Optional.empty();
    }

    private static String buildPrompt() {
        String choices = IntStream.range(0, HANDS.length)
                .mapToObj(i -> i + ":" + HANDS[i].label())
                .collect(Collectors.joining(", "));
        return "手を入力してください（" + choices + "）: ";
    }

    private static Result judge(Hand playerHand, Hand computerHand) {
        if (playerHand == computerHand) {
            return Result.DRAW;
        }
        return playerHand.beats(computerHand) ? Result.WIN : Result.LOSE;
    }
}
