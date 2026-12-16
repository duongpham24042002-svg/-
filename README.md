# 猜數字遊戲 (Number Guessing Game) — Java 期末個人專題

## 一、 專題簡介與製作動機
本專題為一套以 Java 開發的命令列（Console）互動式「猜數字遊戲」。設計目標是結合課堂所學的物件導向程式設計（OOP）概念，打造一個具備完整遊戲流程、難度分級、即時計分、排行榜與玩家統計功能的應用程式，並加入完整的輸入防呆機制以確保操作流暢。

* **作者姓名**：范松陽
* **學號**：B3235365
* **課程名稱**：JAVA 程式設計
## 二、 核心功能說明
1. **多難度猜數字對戰**：
   * 支援三種難度選擇：**簡單（1–50）**、**普通（1–100）**、**困難（1–500）**。
   * 每局限制最多 **10 次**猜測機會，系統會即時提示「太大了！」或「太小了！」。
   * **計分規則**：初始分數 100 分，第 1 次猜中得滿分 100 分，之後每多猜 1 次扣 10 分，猜中最低保底 10 分（`Math.max(100 - (guessCount - 1) * 10, 10)`）；若 10 次內未猜中則該局計 0 分，並公布正確答案。
2. **玩家紀錄與統計查詢**：
   * 自動建立新玩家或載入既有玩家資料，累計**已玩場數**、**總積分**、**最高分**並自動計算**平均分數**。
3. **即時排行榜**：
   * 依據所有玩家的歷史最高分進行由高到低排序，顯示完整名次與最高分紀錄。
4. **輸入防呆與例外處理**：
   * 選單與數字輸入皆透過 `try-catch` 攔截非數字輸入（`NumberFormatException`），避免程式當機。
   * 玩家名稱不可為空白；猜測數字超出該難度範圍（`< 1` 或 `> maxRange`）時會提示重新輸入，且**不會扣除剩餘猜測次數**。
   ## 三、 程式架構與運作流程

### 1. 類別設計與職責分工
本專案共拆分為三個獨立類別，落實職責分離與物件導向設計：

| 檔案名稱 | 類別名稱 | 主要屬性與方法 | 職責與使用技術 |
| :--- | :--- | :--- | :--- |
| `Main.java` | `Main` | `scanner`, `players`<br>`main()`, `showMenu()`, `readInt()`, `findPlayer()`, `playGame()`, `showRanking()`, `showStats()` | 程式進入點與主選單控制（`while`、`switch-case`）；使用 `ArrayList<Player>` 管理玩家列表，並透過 Lambda 排序產生排行榜；封裝 `readInt()` 處理輸入驗證。 |
| `Game.java` | `Game` | `MAX_GUESSES = 10`, `secretNumber`, `maxRange`, `guessCount`, `random`<br>`start()`, `guess()`, `calculateScore()`, `isOutOfGuesses()` | 負責單局遊戲核心邏輯：亂數產生秘密數字（`Random`）、判斷大小、計算得分，並使用 `public static final` 定義最大猜測次數常數。 |
| `Player.java` | `Player` | `name`, `totalScore`, `gamesPlayed`, `bestScore`<br>`Player()`, `updateAfterGame()`, `getAverageScore()`, Getter 方法 | 封裝玩家屬性（`private` 欄位搭配 Getter 方法），透過建構式初始化資料，並提供方法更新戰績與計算平均分。 |

### 2. 系統執行流程
啟動程式 (`Main.main`) → 顯示主選單 (`1. 開始遊戲` / `2. 查看排行榜` / `3. 查看玩家統計` / `0. 離開`) → 選擇 `1` 輸入名字與難度 (`1~3`) → `Game.start()` 產生秘密數字並進入猜數字迴圈（最多 10 次）→ 猜中則 `Game.calculateScore()` 計分並更新 `Player` 戰績，用完次數則計 `0` 分並公布答案 → 選擇 `2` 依最高分降冪排序輸出排行榜 → 選擇 `3` 查詢單一玩家場數、最高分與平均分 → 選擇 `0` 離開程式。
## 四、 執行環境與安裝操作方式

### 1. 執行環境
* **開發語言**：Java（建議 JDK 8 或以上版本）
* **開發／執行工具**：IntelliJ IDEA、Eclipse、VS Code 或系統終端機（Terminal / CMD）

### 2. 編譯與執行步驟（終端機）
請確認 `Main.java`、`Player.java`、`Game.java` 位於同一資料夾中，開啟終端機並執行以下指令：

javac -encoding UTF-8 Main.java Player.java Game.java
java Main

### 3. 使用 IDE 執行（IntelliJ IDEA / Eclipse）
1. 建立一個新的 Java 專案，將三個 `.java` 檔案放入 `src` 資料夾中。
2. 開啟 `Main.java`，點擊 `main` 方法旁的綠色執行按鈕（Run）即可在 Console 開始操作。
<img width="442" height="623" alt="image" src="https://github.com/user-attachments/assets/5d3c2126-ccf7-4125-aaaa-35e860b1805f" />
<img width="580" height="269" alt="image" src="https://github.com/user-attachments/assets/42deaa2b-a650-49b6-88e3-8efc030b95d8" />
<img width="464" height="374" alt="image" src="https://github.com/user-attachments/assets/5b23a136-f9a5-423d-b237-025050f6fe7f" />
<img width="600" height="658" alt="image" src="https://github.com/user-attachments/assets/cc5e8411-c25d-42f7-b1e0-8508af052bf3" />





## 五、 測試案例與驗證（Demo 用）

| 測試類型 | 測試情境與輸入步驟 | 預期系統輸出結果 | 驗證狀態 |
| :--- | :--- | :--- | :--- |
| **正常流程** | 選 `1` → 輸入名字 `Alex` → 選難度 `1`（1–50）→ 依提示猜中答案 | 顯示猜測次數與對應分數（10–100 分），排行榜與玩家統計同步更新 | 通過 |
| **失敗結算** | 連續 10 次皆未猜中秘密數字 | 提示「很可惜，次數用完了！」並公布正確答案，該局計 0 分且場數 +1 | 通過 |
| **非數字防呆** | 在主選單或猜數字時輸入英文字母 `abc` | 觸發 `NumberFormatException` 攔截，提示「輸入錯誤，請輸入數字」且不當機 | 通過 |
| **超出範圍防呆** | 在難度 `1`（1–50）時輸入 `99` 或 `0` | 提示「數字超出範圍」，要求重新輸入且**不扣除剩餘猜測次數** | 通過 |
| **空白名稱防呆** | 開始遊戲時直接按 Enter（空白字串） | 提示「名字不能是空的」並安全返回主選單 | 通過 |
## 六、 參考來源與 AI 協作說明
1. **參考來源**：
   * 課程講義與教材範例（物件導向封裝、集合 `ArrayList`、例外處理 `try-catch`）。
   * Java 官方標準函式庫文件（`java.util.Scanner`、`java.util.Random`、`java.util.ArrayList`）。
2. **AI 協作揭露**：
   * **使用工具**：[請填寫實際使用的 AI 工具，例如：ChatGPT / Gemini]
   * **協作用途**：用於討論專題功能規劃、檢視輸入防呆邏輯（超出範圍不扣次數的設計），以及協助整理 `README.md` 文件格式與簡報架構。
   * **自行整合與修改**：程式類別拆分（`Main`、`Game`、`Player`）、計分公式設計、繁體中文介面訊息及所有測試案例皆由本人親自編寫、除錯並完成實際執行驗證。
