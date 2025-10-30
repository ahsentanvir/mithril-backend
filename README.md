# Mithril Backend

Spring Boot mithril backend application.

## Structure
- `controller` — REST endpoints
- `service` — business logic
- `dao` — in-memory mock repository
- `model` — domain models (`Wallet`, `Transaction`)
- `dto` — response DTOs (`WalletsResponse`, `TransactionsResponse`, `Metadata`)

## Build & Run
```bash
Run from IDE by clicking the Spring Boot run configuration against [BackendApplication.java](src/main/java/com/example/mithril/backend/BackendApplication.java)
# or
mvn spring-boot:run
# or
mvn -DskipTests package && java -jar target/mithril-0.0.1-SNAPSHOT.jar
```

## Docker
```bash
docker build -t mithril_backend:latest .
docker run -p 3000:3000 mithril_backend:latest
```

## Endpoints
- GET /api/v1/wallets
- GET /api/v1/wallets/{walletId}/transactions
```
curl -s http://localhost:3000/api/v1/wallets
curl -s http://localhost:3000/api/v1/wallets/FACEB00C5A5A5A/transactions
```
