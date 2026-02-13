# 1. Base Image (Java 17)
FROM eclipse-temurin:17-jre-alpine

# 2. Set working directory
WORKDIR /app

# 3. Copy JAR vào container
COPY target/demo-0.0.1-SNAPSHOT.jar app.jar

# 4. Expose port Spring Boot
EXPOSE 8080

# 5. Run application
ENTRYPOINT ["java", "-jar", "app.jar"]
