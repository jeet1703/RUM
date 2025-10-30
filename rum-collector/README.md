## RUM Collector (Spring Boot)

Run locally:

```bash
mvn clean install
mvn spring-boot:run
```

Default config uses Postgres at `jdbc:postgresql://localhost:5432/rumdb` with user `rumuser` / `rumpassword`. Update `src/main/resources/application.yml` as needed.

Test collector endpoint:

```bash
curl -X POST http://localhost:8080/collect \
  -H "Content-Type: application/json" \
  -d '{
    "meta": {
      "app": { "name": "test-app", "version": "1.0" },
      "page": { "url": "http://localhost:3000" },
      "session": { "id": "test-session" }
    },
    "measurements": [{
      "type": "web_vitals_lcp",
      "timestamp": "2025-10-30T00:00:00Z",
      "values": { "value": 2400 }
    }]
  }'
```

Query API examples:

- `GET /api/rum/metrics/web-vitals?appName=test-app&startTime=2025-10-29T00:00:00&endTime=2025-10-30T00:00:00`
- `GET /api/rum/errors?appName=test-app&startTime=2025-10-29T00:00:00&endTime=2025-10-30T00:00:00`
- `GET /api/rum/events?appName=test-app&eventName=page_view&startTime=2025-10-29T00:00:00&endTime=2025-10-30T00:00:00`
- `GET /api/rum/performance/summary?appName=test-app&startTime=2025-10-29T00:00:00&endTime=2025-10-30T00:00:00`


