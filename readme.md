# Construir la imagen
docker build -t mi-app-spring .

# Ejecutar el contenedor
docker run -p 8080:8080 mi-app-spring

docker images para comparar


#SIN OPTIMIZAR
# Usar imagen base de Java
FROM openjdk:21-bookworm

# Directorio de trabajo
WORKDIR /app

# Copiar el JAR al contenedor
COPY target/example-app4-0.0.1-SNAPSHOT.jar app.jar

# Exponer puerto
EXPOSE 8080

# Comando de ejecución
ENTRYPOINT ["java", "-jar", "app.jar"]

#optimizado
# --- Etapa 1: Build ---
FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app

# Copiar archivos del proyecto
COPY pom.xml .
COPY src ./src

# Construir la aplicación (salida: JAR)
RUN mvn clean package -DskipTests

# --- Etapa 2: Runtime ---
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copiar solo el JAR generado desde la etapa anterior
COPY --from=builder /app/target/example-app4-0.0.1-SNAPSHOT.jar app.jar

# Exponer puerto
EXPOSE 8080

# Comando de ejecución
ENTRYPOINT ["java", "-jar", "app.jar"]


#Subir la imagen
docker login

docker build -t usuario/example-app:1.0 .
docker images
docker push usuario/example-app:1.0
docker pull usuario/example-app:1.0

