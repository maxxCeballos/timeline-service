# timeline-service

## Run with Docker Compose

Start the application and PostgreSQL services:

```sh
docker compose up --build
```

The app is available at <http://localhost:8080>; check it at <http://localhost:8080/health>.
PostgreSQL is exposed on port `5432`. Its local-development defaults are database `timeline`,
user `timeline`, and password `timeline`. Override them with `POSTGRES_DB`, `POSTGRES_USER`,
and `POSTGRES_PASSWORD` environment variables.

The PostgreSQL data is kept in the `postgres_data` volume when the stack is stopped with
`docker compose down`. The current application does not connect to PostgreSQL.