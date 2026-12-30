# Stage 1: Build the application
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app

# Copy Gradle wrapper and configuration files first to cache dependencies
COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

# Copy source code and build the application JAR
COPY src ./src
RUN ./gradlew bootJar --no-daemon -x test

# Stage 2: Create lightweight runtime image
FROM eclipse-temurin:17-jre
WORKDIR /app

# Create a non-root system user and group for security
RUN groupadd -r spring && useradd -r -g spring spring
USER spring:spring

# Copy built artifact from builder stage
COPY --from=builder --chown=spring:spring /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
