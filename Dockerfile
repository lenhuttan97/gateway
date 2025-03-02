FROM gradle:8.11.1-jdk17 AS builder

WORKDIR /app

COPY . .

#RUN rm -rf /home/gradle/.gradle/caches
#RUN gradle clean build --no-daemon --refresh-dependencies

FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY --from=builder /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
