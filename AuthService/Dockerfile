# Stage 1: Build (The "Heavy" stage)
FROM gradle:8.5-jdk21-alpine AS build
WORKDIR /app

# Copy configuration and source
COPY gradlew settings.gradle ./
COPY gradle ./gradle
COPY app ./app

# Build the application
RUN chmod +x gradlew
RUN ./gradlew :app:assemble -x test



# Stage 2: Run (The "Lean" stage)
FROM eclipse-temurin:21-jre-alpine AS run
WORKDIR /app

# Copy ONLY the built jar from the build stage
COPY --from=build /app/app/build/libs/*.jar app.jar

# Run the application
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]