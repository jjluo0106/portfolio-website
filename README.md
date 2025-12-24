# 作品集網站專案 (Portfolio Website)

這是一個使用 Java Spring Boot 和 Thymeleaf 技術棧從零開始建立的完整作品集網站。專案包含前台展示、後台管理、資料庫整合以及 Docker 部署配置，旨在為 Java 工程師提供一個現代化、可擴展的作品展示平台。

## 專案特色

- **現代化技術棧**：基於 Spring Boot 2.7、Java 11 和 Thymeleaf，提供穩定高效的開發體驗。
- **完整功能模組**：包含專案管理、訪客留言、後台審核等核心功能。
- **前後端分離架構**：採用經典的 MVC 模式，結構清晰，易於維護。
- **雙資料庫支援**：開發環境使用 H2 記憶體資料庫，生產環境支援 MySQL。
- **容器化部署**：提供 `Dockerfile` 和 `docker-compose.yml`，一鍵啟動應用程式與資料庫。
- **響應式設計**：前端頁面使用純 CSS 實現，兼容桌面和行動裝置。

## 技術棧

| 分類 | 技術 | 說明 |
|---|---|---|
| **後端** | Spring Boot, Spring MVC, Spring Data JPA | 核心框架，處理 Web 請求與資料庫操作 |
| **前端** | Thymeleaf, HTML, CSS, JavaScript | 伺服器端渲染模板引擎與前端基礎技術 |
| **資料庫** | H2 (開發), MySQL (生產) | 關聯式資料庫，用於儲存專案與留言資料 |
| **建置工具** | Maven | 專案依賴管理與建置工具 |
| **部署** | Docker, Docker Compose | 容器化部署方案 |
| **開發輔助** | Lombok, Spring Boot DevTools | 簡化程式碼與提供開發熱重載 |

## 專案結構

```
portfolio-website/
├── .gitignore
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/portfolio/
│   │   │   ├── config/         # Spring 配置
│   │   │   ├── controller/     # 控制器 (前台與後台)
│   │   │   ├── dto/            # 資料傳輸物件
│   │   │   ├── model/          # JPA 實體
│   │   │   ├── repository/     # 資料存取層
│   │   │   ├── service/        # 業務邏輯層
│   │   │   └── PortfolioApplication.java # 主應用程式
│   │   └── resources/
│   │       ├── static/         # 靜態資源 (CSS, JS, 圖片)
│   │       ├── templates/      # Thymeleaf 模板
│   │       ├── application.properties      # 開發環境配置
│   │       └── application-prod.properties # 生產環境配置
│   └── test/                   # 測試程式碼
└── target/                     # Maven 建置輸出
```

## 快速啟動指南

### 環境要求

- Java 11 或更高版本
- Maven 3.6 或更高版本
- Docker 和 Docker Compose (推薦)

### 1. 本地開發環境啟動 (使用 H2 資料庫)

這種方式最簡單，無需安裝資料庫，所有資料將儲存在專案根目錄的 `data/` 資料夾下。

1.  **克隆或下載專案**

2.  **進入專案目錄**
    ```bash
    cd portfolio-website
    ```

3.  **使用 Maven 啟動應用程式**
    ```bash
    mvn spring-boot:run
    ```

4.  **訪問應用程式**
    - **前台網站**：[http://localhost:8080](http://localhost:8080)
    - **管理後台**：[http://localhost:8080/admin](http://localhost:8080/admin)
    - **H2 資料庫控制台**：[http://localhost:8080/h2-console](http://localhost:8080/h2-console)
      - **JDBC URL**：`jdbc:h2:file:./data/portfolio`
      - **Username**：`sa`
      - **Password**：(留空)

### 2. Docker 部署 (使用 MySQL 資料庫)

這種方式模擬生產環境，會同時啟動應用程式和 MySQL 資料庫兩個容器。

1.  **確保 Docker 已安裝並運行**

2.  **進入專案目錄**
    ```bash
    cd portfolio-website
    ```

3.  **使用 Docker Compose 建置並啟動服務**
    ```bash
    docker-compose up --build
    ```
    加上 `-d` 參數可以在背景運行。

4.  **訪問應用程式**
    - **前台網站**：[http://localhost:8080](http://localhost:8080)
    - **管理後台**：[http://localhost:8080/admin](http://localhost:8080/admin)

5.  **停止服務**
    ```bash
    docker-compose down
    ```

## 使用說明

### 管理後台

管理後台是網站的核心，您可以在此管理所有內容。

- **專案管理**：
  - 新增、編輯和刪除您的作品專案。
  - 可以設定專案為「精選」，使其顯示在首頁。
  - 可以設定專案為「未發布」，暫時隱藏專案。
  - 「顯示順序」欄位可以控制專案在列表頁的排序，數字越小越靠前。

- **留言管理**：
  - 查看所有訪客留言，分為「待審核」和「已審核」兩類。
  - 只有審核通過的留言才會顯示在對應的專案詳情頁。

### 客製化指南

- **修改個人資訊**：前往 `src/main/resources/templates/about.html` 和 `contact.html` 修改您的個人簡介、聯絡方式等資訊。
- **調整樣式**：所有 CSS 樣式都在 `src/main/resources/static/css/` 目錄下，您可以直接修改 `style.css` 和 `admin.css` 來調整網站外觀。
- **生產環境資料庫配置**：修改 `docker-compose.yml` 和 `src/main/resources/application-prod.properties` 中的資料庫密碼。

## 未來擴展方向

- **使用者認證**：為管理後台增加 Spring Security 登入驗證，保護後台安全。
- **檔案上傳**：將圖片等靜態資源改為本地上傳，而不是使用外部 URL。
- **API 文件**：整合 Swagger 或 Spring REST Docs，自動生成 API 文件。
- **單元測試與整合測試**：撰寫更完整的測試案例，確保程式碼品質。

希望這個專案能幫助您快速建立一個屬於自己的作品網站！
