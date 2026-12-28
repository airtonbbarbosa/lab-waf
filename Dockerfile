FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/*.jar sec-0.0.1-SNAPSHOT.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "sec-0.0.1-SNAPSHOT.jar"]
