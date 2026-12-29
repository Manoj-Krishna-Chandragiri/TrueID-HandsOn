# Stage 1: Build the JAR using Maven and Java 21
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app

# Copy pom.xml first and download dependencies (cached across builds)
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copy source code and package the app
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# Stage 2: Run the app using a small Java 21 runtime image
FROM eclipse-temurin:21-jre
WORKDIR /app

# Create a non-root user for security
RUN groupadd -r spring && useradd -r -g spring spring

# Copy only the built JAR from Stage 1
COPY --from=builder /app/target/*.jar app.jar
RUN chown spring:spring app.jar

USER spring

EXPOSE 8761

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]