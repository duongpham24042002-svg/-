public class Player {

    // Thuộc tính (dữ liệu) của người chơi
    // private = đóng gói: bên ngoài không sửa trực tiếp được
    private String name;        // tên người chơi
    private int totalScore;     // tổng điểm tích lũy
    private int gamesPlayed;    // số ván đã chơi
    private int bestScore;      // điểm cao nhất

    // Constructor: chạy khi tạo object mới bằng "new Player(...)"
    public Player(String name) {
        this.name = name;
        this.totalScore = 0;
        this.gamesPlayed = 0;
        this.bestScore = 0;
    }

    // Cập nhật dữ liệu sau khi chơi xong một ván
    public void updateAfterGame(int score) {
        totalScore += score;      // cộng điểm vào tổng
        gamesPlayed++;            // tăng số ván lên 1
        if (score > bestScore) {  // nếu điểm ván này cao hơn kỷ lục cũ
            bestScore = score;    // thì cập nhật kỷ lục
        }
    }

    // Tính điểm trung bình mỗi ván
    public double getAverageScore() {
        if (gamesPlayed == 0) {   // tránh chia cho 0 khi chưa chơi ván nào
            return 0;
        }
        return (double) totalScore / gamesPlayed;
    }

    // Getter: cho phép bên ngoài ĐỌC dữ liệu (nhưng không sửa trực tiếp)
    public String getName() { return name; }
    public int getTotalScore() { return totalScore; }
    public int getGamesPlayed() { return gamesPlayed; }
    public int getBestScore() { return bestScore; }
}
