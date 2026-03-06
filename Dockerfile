# =========================
# Etapa 1: Compilacion
# =========================
FROM maven:3-eclipse-temurin-17 as mvn_build

LABEL description="Imagen de compilacion" \
  version="1.0" \
  maintainer="Efrain Hernandez <efranem@outlook.com>"

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests


# =========================
# Etapa 2: Runtime
# =========================
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY --from=mvn_build /app/target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT java -jar app.jar \
           --spring.datasource.url=${DATABASE_URL}/invex \
           --spring.datasource.username=${DATABASE_USER} \
           --spring.datasource.password=${DATABASE_PASS}
