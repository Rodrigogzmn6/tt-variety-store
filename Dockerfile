# Base image using Eclipse Temurin JDK 21 with Maven for building the application
FROM eclipse-temurin:21-jdk-jammy
ARG JAR_FILE=target/tt-variety-store-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT [ "java", "-jar", "app.jar" ]