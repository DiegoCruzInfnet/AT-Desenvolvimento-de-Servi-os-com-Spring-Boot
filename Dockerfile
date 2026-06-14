#Build
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

# Copia o wrapper do Maven e o pom primeiro (cache de dependências)
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline -B

# Copia o código e empacota (pula testes no build da imagem)
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copia apenas o JAR gerado do estágio de build
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]