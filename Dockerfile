FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/sistema-gimnasio-1.0-SNAPSHOT-jar-with-dependencies.jar app.jar

CMD ["java", "-jar", "app.jar"]
