FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/ms-producto-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 86
ENTRYPOINT ["java","-jar","/app/app.jar"]
