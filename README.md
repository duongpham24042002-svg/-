# 猜數字遊戲（NumberGuessingGame）

作者：【姓名】　學號：【學號】　課程：JAVA 程式設計　期末個人專題

## 1. 簡介
這是一個使用 Java 撰寫的主控台（console）猜數字遊戲。
電腦會隨機產生一個數字，玩家輸入猜測，程式提示「太大了」或「太小了」，
猜對後依猜測次數計分，並記錄排行榜與玩家統計。
設計動機：【例如：想做一個規則簡單、能立即互動的小遊戲】

## 2. 功能
1. 開始遊戲：選擇難度（簡單 1–50、普通 1–100、困難 1–500），猜數字並計分。
   猜得越少次分數越高（第 1 次猜中 100 分，每多猜一次扣 10 分，最低 10 分）。
2. 查看排行榜：依每位玩家的最高分由高到低排序。
3. 查看玩家統計：輸入玩家名字，顯示已玩場數、最高分、平均分。
4. 錯誤處理：輸入文字、數字超出範圍、找不到玩家時顯示提示，程式不會當機。
【如果你自己新增了功能，請在這裡補充，例如：最多猜 10 次、「很接近了」提示】

## 3. 執行環境與執行方式
- JDK 版本：【例如 17】
- 開發工具：【IntelliJ IDEA / Eclipse / 終端機】
- 作業系統：【Windows / macOS】

終端機執行方式（在檔案所在資料夾）：
    javac -encoding UTF-8 *.java
    java Main

使用 IntelliJ 或 Eclipse：開啟專案後，對 Main.java 按 Run 即可。
若 Windows 終端機中文顯示亂碼，請先輸入 chcp 65001 再執行。

## 4. 程式架構
| 檔案 | 說明 |
|---|---|
| Player.java | 玩家類別：名字、總分、場數、最高分；updateAfterGame()、getAverageScore() |
| Game.java | 遊戲邏輯：start() 產生數字、guess() 判斷大小、calculateScore() 計分 |
| Main.java | 主程式：選單、readInt() 輸入檢查、findPlayer()、showRanking()、showStats() |

使用到的課程概念：
- 自訂類別與物件（Player、Game）
- 建構式與封裝（private 屬性＋getter）
- static 方法與變數（Main 中的方法）
- ArrayList 儲存多位玩家
- 條件判斷（if、switch）與迴圈（while、for）
- 方法拆分
- try-catch 處理 NumberFormatException
- <img width="418" height="296" alt="image" src="https://github.com/user-attachments/assets/5c50341e-9298-44c0-8956-9a9c0d1afbdf" />
- <img width="697" height="718" alt="image" src="https://github.com/user-attachments/assets/949be3d8-b790-42bd-9d05-d9cbdd8fdf8b" />
<img width="642" height="557" alt="image" src="https://github.com/user-attachments/assets/aa83e03a-0814-4a20-9bd2-040ccf7e798f" />





## 5. 參考來源與 AI 協作說明
參考來源：
- 【例如：課本第 X 章、教師上課範例】
- Java 官方 API 文件（Scanner、Random、ArrayList）

AI 協作：
- 使用工具：Claude（Anthropic）
- AI 協助：題目規劃、類別設計、程式初稿與逐段說明、README 初稿
- 我自己完成：閱讀理解全部程式、【修改了哪些功能】、【改了哪些變數與提示文字】、
  自行測試（正常案例與特殊案例）
- 詳細說明請見「AI 協作說明」文件

## 6. 已知限制與未來改進
- 資料只存在記憶體中，程式關閉後排行榜會消失。
- 目前只有文字介面，沒有圖形介面（GUI）。
- 未來可改進：將成績存成檔案、加入 GUI、加入更多難度或提示。
