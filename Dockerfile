# Fase de construcción
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
# Damos permisos de ejecución al wrapper por si acaso
RUN chmod +x mvnw
# Ejecutamos el build usando el wrapper para asegurar consistencia
RUN ./mvnw clean package -DskipTests

# Fase de ejecución
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
# Límites de memoria para el plan gratuito
ENTRYPOINT ["java", "-Xmx300m", "-Xss512k", "-jar", "app.jar"]
