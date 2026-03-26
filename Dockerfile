FROM gradle:9.4.1-jdk25 AS cache

RUN mkdir -p /home/gradle/cache_home

ENV GRADLE_USER_HOME=/home/gradle/cache_home

COPY build.gradle.* gradle.properties /home/gradle/app/
COPY gradle /home/gradle/app/gradle

WORKDIR /home/gradle/app
RUN gradle dependencies --no-daemon

FROM gradle:9.4.1-jdk25 AS build

COPY --from=cache /home/gradle/cache_home /home/gradle/.gradle
COPY --chown=gradle:gradle . /home/gradle/src

WORKDIR /home/gradle/src

RUN gradle :farecalc-api:buildFatJar :farecalc-batch:build --no-daemon

FROM eclipse-temurin:25 AS runtime-api

EXPOSE 8080

WORKDIR /app
COPY --from=build /home/gradle/src/farecalc-api/build/libs/*-all.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]

FROM eclipse-temurin:25 AS runtime-batch

WORKDIR /app
COPY --from=build /home/gradle/src/farecalc-batch/build/libs/*.jar batch.jar

ENTRYPOINT ["java", "-jar", "batch.jar"]