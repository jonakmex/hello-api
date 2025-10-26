# Use a lightweight JRE image
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Copy your built jar (adjust name as needed)
COPY build/libs/*.jar app.jar

# Expose default Spring Boot port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "/app/app.jar"]