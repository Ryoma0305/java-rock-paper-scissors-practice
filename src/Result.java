public enum Result {
    WIN("あなたの勝ち！"),
    LOSE("あなたの負け・・・"),
    DRAW("あいこです。もう一度！");

    private final String message;

    Result(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
