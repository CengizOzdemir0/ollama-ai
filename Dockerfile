# ─────────────────────────────────────────────
# Stage 1: Build with Maven
# ─────────────────────────────────────────────
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

# Önce pom.xml kopyala → bağımlılıkları cache'le
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Kaynak kodunu kopyala ve derle
COPY src ./src
RUN mvn clean package -DskipTests -B

# ─────────────────────────────────────────────
# Stage 2: Run with slim JRE
# ─────────────────────────────────────────────
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

# Güvenlik: root olmayan kullanıcı
RUN addgroup --system spring && adduser --system --ingroup spring spring
USER spring:spring

# JAR dosyasını kopyala
COPY --from=builder /app/target/*.jar app.jar

# Port
EXPOSE 8080

# Uygulama çalıştır
ENTRYPOINT ["java", "-jar", "app.jar"]
