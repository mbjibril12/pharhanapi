# START STAGE 1
FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR /app
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
RUN chmod +x ./gradlew
# For Spring Boot, 'bootJar' is the specific task to create the runnable artifact
# We run it once here just to cache dependencies
RUN ./gradlew bootJar --no-daemon -x test || return 0

COPY src src
# Run the build again with sources present
RUN ./gradlew bootJar --no-daemon -x test

# START STAGE 2
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
# Copy specific Spring Boot executable JAR
# Make sure your build.gradle defines the jar name, or use the wildcard approach from Example 1
COPY --from=builder /app/build/libs/myapp.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]