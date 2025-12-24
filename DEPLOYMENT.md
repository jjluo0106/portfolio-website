# 部署指南

本文件說明如何將作品集網站部署到雲端平台，實現永久在線訪問。

## 方案一：Railway 部署（推薦）

Railway 是最簡單的部署方案，支援 Java Spring Boot，提供免費方案。

### 步驟 1：準備 GitHub 儲存庫

1. **在 GitHub 上建立新儲存庫**
   - 前往 [GitHub](https://github.com/new)
   - 儲存庫名稱：`portfolio-website`（或您喜歡的名稱）
   - 設定為 Public 或 Private
   - **不要**勾選「Add a README file」

2. **將專案推送到 GitHub**
   
   在專案根目錄執行以下命令：
   
   ```bash
   # 初始化 Git 儲存庫
   git init
   
   # 添加所有檔案
   git add .
   
   # 提交變更
   git commit -m "Initial commit: Portfolio website with Spring Boot"
   
   # 連接到 GitHub 儲存庫（請替換為您的 GitHub 使用者名稱和儲存庫名稱）
   git remote add origin https://github.com/YOUR_USERNAME/portfolio-website.git
   
   # 推送到 GitHub
   git branch -M main
   git push -u origin main
   ```

### 步驟 2：部署到 Railway

1. **註冊 Railway 帳號**
   - 前往 [Railway.app](https://railway.app/)
   - 使用 GitHub 帳號登入

2. **建立新專案**
   - 點擊「New Project」
   - 選擇「Deploy from GitHub repo」
   - 選擇您剛才建立的 `portfolio-website` 儲存庫

3. **配置環境變數**
   
   Railway 會自動偵測 Spring Boot 專案並開始建置。您需要設定以下環境變數：
   
   - `SPRING_PROFILES_ACTIVE` = `prod`
   - `PORT` = `8080`（通常會自動設定）

4. **添加資料庫（可選）**
   
   如果您想使用 PostgreSQL 而不是 H2：
   
   - 在 Railway 專案中點擊「New」
   - 選擇「Database」→「PostgreSQL」
   - Railway 會自動設定 `DATABASE_URL` 環境變數
   - 更新 `application-prod.properties`，將 `spring.jpa.database-platform` 改為 `org.hibernate.dialect.PostgreSQLDialect`

5. **取得網站網址**
   
   - 在 Railway 專案的「Settings」→「Networking」中
   - 點擊「Generate Domain」
   - 您會得到一個類似 `your-app.up.railway.app` 的網址

### 步驟 3：訪問您的網站

部署完成後，您可以透過 Railway 提供的網址訪問網站：

- **前台網站**：`https://your-app.up.railway.app`
- **管理後台**：`https://your-app.up.railway.app/admin`

---

## 方案二：Render 部署

Render 也是一個優秀的免費部署平台。

### 步驟

1. **註冊 Render 帳號**
   - 前往 [Render.com](https://render.com/)
   - 使用 GitHub 帳號登入

2. **建立新 Web Service**
   - 點擊「New」→「Web Service」
   - 連接您的 GitHub 儲存庫
   - 選擇 `portfolio-website`

3. **配置建置設定**
   
   Render 會自動偵測 `render.yaml` 配置檔，或手動設定：
   
   - **Build Command**：`mvn clean package -DskipTests`
   - **Start Command**：`java -jar target/portfolio-website-1.0.0.jar`
   - **Environment**：選擇「Java」

4. **設定環境變數**
   
   - `SPRING_PROFILES_ACTIVE` = `prod`
   - `JAVA_TOOL_OPTIONS` = `-Xmx512m`

5. **部署**
   
   點擊「Create Web Service」，Render 會自動建置並部署您的應用程式。

---

## 方案三：Docker + VPS 部署

如果您有自己的伺服器（如 AWS EC2、Google Cloud、阿里雲等），可以使用 Docker 部署。

### 步驟

1. **在伺服器上安裝 Docker 和 Docker Compose**

2. **克隆專案到伺服器**
   ```bash
   git clone https://github.com/YOUR_USERNAME/portfolio-website.git
   cd portfolio-website
   ```

3. **使用 Docker Compose 啟動**
   ```bash
   docker-compose up -d
   ```

4. **配置反向代理（Nginx）**
   
   如果您想使用自己的網域名稱，需要配置 Nginx 反向代理並設定 SSL 憑證（Let's Encrypt）。

---

## 常見問題

### Q1：部署後資料會遺失嗎？

如果使用 H2 資料庫，每次重新部署時資料可能會遺失。建議使用 Railway 或 Render 提供的 PostgreSQL/MySQL 資料庫服務。

### Q2：如何更新網站內容？

只需將變更推送到 GitHub，Railway 或 Render 會自動重新部署：

```bash
git add .
git commit -m "Update content"
git push
```

### Q3：如何保護管理後台？

目前管理後台沒有登入驗證。建議在未來版本中整合 Spring Security 來保護後台安全。

### Q4：免費方案有什麼限制？

- **Railway**：每月 $5 美元額度，約可運行 500 小時
- **Render**：免費方案會在 15 分鐘無活動後休眠，訪問時需要等待喚醒

---

## 下一步

部署完成後，您可以：

1. 在管理後台新增您的作品專案
2. 自訂「關於」和「聯絡」頁面的內容
3. 調整 CSS 樣式以符合您的個人風格
4. 整合 Google Analytics 追蹤訪客數據
5. 添加 Spring Security 保護管理後台

祝您部署順利！
