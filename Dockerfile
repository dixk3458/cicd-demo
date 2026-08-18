FROM eclipse-temurin:21-jre-ubi9-minimal

WORKDIR /app

COPY build/libs/cicd-demo.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
