import java.util.Random;

public class Game {
    public static final int MAX_GUESSES = 10;   // số lần đoán tối đa

    private int secretNumber;   // số bí mật
    private int maxRange;       // số lớn nhất của khoảng đoán
    private int guessCount;     // số lần đã đoán
    private Random random = new Random();

    // Bắt đầu ván mới theo độ khó (1 = dễ, 2 = vừa, 3 = khó)
    public void start(int difficulty) {
        if (difficulty == 1) {
            maxRange = 50;
        } else if (difficulty == 2) {
            maxRange = 100;
        } else {
            maxRange = 500;
        }
        secretNumber = random.nextInt(maxRange) + 1;  // số từ 1 đến maxRange
        guessCount = 0;
    }

    // Trả về: 1 = đoán quá cao, -1 = quá thấp, 0 = đúng
    public int guess(int number) {
        guessCount++;
        if (number > secretNumber) {
            return 1;
        } else if (number < secretNumber) {
            return -1;
        }
        return 0;
    }

    // Đoán càng ít lần điểm càng cao, thấp nhất là 10
    public int calculateScore() {
        int score = 100 - (guessCount - 1) * 10;
        return Math.max(score, 10);
    }

    // Kiểm tra đã hết lượt đoán chưa
    public boolean isOutOfGuesses() {
        return guessCount >= MAX_GUESSES;
    }

    public int getSecretNumber() { return secretNumber; }
    public int getMaxRange() { return maxRange; }
    public int getGuessCount() { return guessCount; }
}
