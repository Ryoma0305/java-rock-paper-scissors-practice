import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    private static final Hand[] HANDS = Hand.values();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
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

                System.out.println("あなたの手: " + playerHand.getLabel());
                System.out.println("コンピュータの手: " + computerHand.getLabel());

                Result result = judge(playerHand, computerHand);
                System.out.println(result.getMessage());
                if (result != Result.DRAW) {
                    break;
                }
                System.out.println();
            }
        }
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

            System.out.println("0～2のいずれかの整数を入力してください");
        }
    }

    private static Optional<Hand> parseHand(String input) {
        try {
            return Hand.fromNumber(Integer.parseInt(input));
        } catch (NumberFormatException e) {
            // 無効な入力として扱う
            return Optional.empty();
        }
    }

    private static String buildPrompt() {
        String choices = Arrays.stream(HANDS)
                .map(hand -> hand.getNumber() + ":" + hand.getLabel())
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
