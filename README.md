# Order Management - Spring Boot (H2)

## Run
- Build: `mvn clean package`
- Run: `mvn spring-boot:run` or run the generated jar in `target/`

## Endpoints
- POST /api/orders
- GET /api/orders/{id}
- PUT /api/orders/{id}/status?status=PENDING|PROCESSING|SHIPPED|DELIVERED|CANCELLED
- GET /api/orders?status=PROCESSING
- DELETE /api/orders/{id}

H2 console: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:orderdb
