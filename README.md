Microservices project (Usuarios, Producto, Operacion)

Each microservice is a Spring Boot application:
- ms-usuarios (MongoDB) port 85, DB port 27019, endpoint: POST /api/auth/login
- ms-producto (Postgres) port 86, DB port 5439, endpoint: PUT /api/producto/actualizarPrecio?id=...&nuevoPrecio=...
- ms-operacion (MySQL) port 87, DB port 3309, endpoint: POST /api/operacion/registrar

Considerations implemented:
- Swagger/OpenAPI via springdoc (accessible at /swagger-ui.html for each service)
- Logging errors to logs/errors.txt using logback configuration
- DTOs and mappers to avoid exposing internal models
- Centralized ApiRoutes constants for route paths
- Global exception handler (returns structured JSON)
- DB init scripts in db-scripts/
- Docker Compose to run databases
- Dockerfiles for each microservice (copy built jar)

How to run:
1. Start databases with: docker compose up -d
2. Build each microservice: cd ms-usuarios && mvn package
   Then run: java -jar target/ms-usuarios-0.0.1-SNAPSHOT.jar
   Do similarly for ms-producto and ms-operacion.
3. Access Swagger for each service at http://localhost:{port}/swagger-ui.html

Note: sample data (3 records) are created at application startup by CommandLineRunner in each service.


Docker-compose updated to optionally build and run the microservices themselves.

To build and run everything with Docker Compose (databases + apps):
1. Build jars locally: mvn -f ms-usuarios package && mvn -f ms-producto package && mvn -f ms-operacion package
2. Then run: docker compose up --build
This will build each microservice image using the Dockerfile in each service and run them.
