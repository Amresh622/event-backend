# Use Java 21
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copy Maven wrapper and project files
COPY . .

# Build the project
RUN ./mvnw clean package -DskipTests

# Expose port
EXPOSE 8080

# Run the jar
ENTRYPOINT ["java", "-jar", "target/event-0.0.1-SNAPSHOT.jar"]
