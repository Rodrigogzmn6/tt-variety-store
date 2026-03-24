# Etapa 1: Construcción (Build)
# Usamos una imagen de Maven para compilar el proyecto
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copiamos el archivo de configuración de dependencias
COPY pom.xml .
# Descargamos las dependencias (esto ayuda a cachear capas y acelerar builds futuros)
RUN mvn dependency:go-offline

# Copiamos el código fuente y compilamos el JAR
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Ejecución (Run)
# Usamos una imagen más ligera que solo tiene el JRE para correr la app
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Copiamos el JAR generado en la etapa anterior
# Nota: El nombre del JAR debe coincidir con el generado en el pom.xml
COPY --from=build /app/target/tt-variety-store-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]