FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/ms-operacion-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 87
ENTRYPOINT ["java","-jar","/app/app.jar"]
