import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Player> players = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("請選擇：");
            switch (choice) {
                case 1:
                    playGame();
                    break;
                case 2:
                    showRanking();
                    break;
                case 3:
                    showStats();
                    break;
                case 0:
                    running = false;
                    System.out.println("再見！");
                    break;
                default:
                    System.out.println("沒有這個選項，請重新輸入");
            }
        }
    }

    // Hiện menu
    private static void showMenu() {
        System.out.println("\n===== 猜數字遊戲 =====");
        System.out.println("1. 開始遊戲");
        System.out.println("2. 查看排行榜");
        System.out.println("3. 查看玩家統計");
        System.out.println("0. 離開");
    }

    // Đọc một số nguyên, nhập sai thì báo lỗi và bắt nhập lại
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("輸入錯誤，請輸入數字");
            }
        }
    }

    // Tìm người chơi theo tên, không có thì trả về null
    private static Player findPlayer(String name) {
        for (Player p : players) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    // Chức năng 1: chơi một ván (có giới hạn số lần đoán)
    private static void playGame() {
        System.out.print("請輸入你的名字：");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("名字不能是空的");
            return;
        }

        Player player = findPlayer(name);
        if (player == null) {          // người mới thì tạo object mới
            player = new Player(name);
            players.add(player);
        }

        int difficulty = readInt("選擇難度 (1=簡單 1-50, 2=普通 1-100, 3=困難 1-500)：");
        while (difficulty < 1 || difficulty > 3) {
            difficulty = readInt("請輸入 1 到 3：");
        }

        Game game = new Game();
        game.start(difficulty);

        boolean won = false;
        while (!won && !game.isOutOfGuesses()) {      // còn lượt và chưa đoán trúng
            int remaining = Game.MAX_GUESSES - game.getGuessCount();
            int number = readInt("請猜一個 1 到 " + game.getMaxRange()
                    + " 的數字（剩 " + remaining + " 次）：");
            if (number < 1 || number > game.getMaxRange()) {
                System.out.println("數字超出範圍");
                continue;              // không tính vào lượt đoán
            }
            int result = game.guess(number);
            if (result > 0) {
                System.out.println("太大了！");
            } else if (result < 0) {
                System.out.println("太小了！");
            } else {
                won = true;
            }
        }

        if (won) {
            int score = game.calculateScore();
            player.updateAfterGame(score);
            System.out.println("恭喜答對！你猜了 " + game.getGuessCount() + " 次，得到 " + score + " 分");
        } else {
            player.updateAfterGame(0);    // thua: 0 điểm nhưng vẫn tính 1 ván
            System.out.println("很可惜，次數用完了！答案是 " + game.getSecretNumber());
        }
    }

    // Chức năng 2: bảng xếp hạng theo điểm cao nhất
    private static void showRanking() {
        if (players.isEmpty()) {
            System.out.println("目前還沒有玩家");
            return;
        }
        ArrayList<Player> sorted = new ArrayList<>(players);
        sorted.sort((a, b) -> b.getBestScore() - a.getBestScore());  // điểm cao đứng trước

        System.out.println("\n===== 排行榜 =====");
        for (int i = 0; i < sorted.size(); i++) {
            Player p = sorted.get(i);
            System.out.println((i + 1) + ". " + p.getName() + "  最高分：" + p.getBestScore());
        }
    }

    // Chức năng 3: thống kê một người chơi
    private static void showStats() {
        System.out.print("請輸入玩家名字：");
        Player p = findPlayer(scanner.nextLine().trim());
        if (p == null) {
            System.out.println("找不到這位玩家");
            return;
        }
        System.out.println("玩家：" + p.getName());
        System.out.println("已玩場數：" + p.getGamesPlayed());
        System.out.println("最高分：" + p.getBestScore());
        System.out.printf("平均分：%.1f%n", p.getAverageScore());
    }
}
