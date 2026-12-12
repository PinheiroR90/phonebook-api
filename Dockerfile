    # ESTÁGIO 1: Construção da aplicação
    FROM maven:3.9.9-eclipse-temurin-21 AS build

    WORKDIR /app

    # Copia as configurações e o código-fonte
    COPY pom.xml .
    COPY src ./src

    # Compila, executa os testes e gera o JAR. (por equanto pular os testes: -DskipTests)
    #RUN mvn clean package -DskipTests -U
    RUN mvn clean package -DskipTests -U -Djava.net.preferIPv4Stack=true -Dmaven.repo.remote=https://repo1.maven.org/maven2/

    # ESTÁGIO 2: Execução da aplicação
    FROM eclipse-temurin:21-jre

    WORKDIR /app

    # Copia somente o JAR gerado no estágio anterior
    COPY --from=build /app/target/*.jar app.jar

    # Documenta a porta utilizada pela aplicação
    EXPOSE 8080

    # Inicializa o Spring Boot
#    ENTRYPOINT ["java", "-jar", "app.jar"]
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar app.jar"]