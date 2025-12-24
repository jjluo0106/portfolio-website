# 多階段建置 Dockerfile

# 第一階段：建置應用程式
FROM maven:3.8-openjdk-11 AS build
WORKDIR /app

# 複製 pom.xml 並下載依賴（利用 Docker 快取）
COPY pom.xml .
RUN mvn dependency:go-offline -B

# 複製源碼並建置
COPY src ./src
RUN mvn clean package -DskipTests

# 第二階段：執行應用程式
FROM openjdk:11-jre-slim
WORKDIR /app

# 建立非 root 使用者
RUN useradd -m -u 1000 appuser && chown -R appuser:appuser /app
USER appuser

# 從建置階段複製 JAR 檔案
COPY --from=build /app/target/*.jar app.jar

# 暴露端口
EXPOSE 8080

# 健康檢查
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# 啟動應用程式
ENTRYPOINT ["java", "-jar", "-Djava.security.egd=file:/dev/./urandom", "app.jar"]
