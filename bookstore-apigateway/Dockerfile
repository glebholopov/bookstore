FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY bookstore-apigateway/build/libs/*.jar app.jar

EXPOSE 80
ENTRYPOINT ["java", "-jar", "app.jar"]