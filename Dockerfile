# Stage 1: Create jar file from maven
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY src/main/java/com/nyrissa/wholesale_portal .
RUN mvn clean package -DskipTests

# Stage 2: Run jar from java 21
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]