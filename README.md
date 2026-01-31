## Levantar DB
docker compose up -d

## Ejecutar app
./gradlew bootRun

## Ejecutar tests + coverage
./gradlew test jacocoTestReport

## Ver coverage
build/reports/jacoco/test/html/index.html
