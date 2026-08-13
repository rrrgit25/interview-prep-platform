# Interviewly

A portfolio-grade mock interview platform built to demonstrate Angular, Java Spring Boot, REST API design, relational persistence, OAuth2 resource-server security, and Google Cloud deployment skills.

## Architecture

- `frontend/`: Angular standalone UI with typed HTTP integration and responsive dashboard.
- `backend/`: Spring Boot API using a controller/service/repository boundary, Jakarta validation, uniform API errors, Flyway migrations, Actuator probes, and profile-based configuration.
- `infra/cloud-run/`: Cloud Build definition for a Cloud Run API container.

## Run locally

1. Start the API: `cd backend && ./mvnw spring-boot:run`
2. Start the UI: `cd frontend && npm start -- --proxy-config proxy.conf.json`
3. Open `http://localhost:4200`

The local profile uses an in-memory H2 database. Production expects Cloud SQL PostgreSQL via `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`, plus a Google Identity Platform-compatible JWT issuer in `JWT_ISSUER_URI`.

## GCP deployment

Build the API image with `gcloud builds submit --config infra/cloud-run/cloudbuild-api.yaml --substitutions=_AR_HOSTNAME=REGION-docker.pkg.dev,_REPOSITORY=REPOSITORY`. Deploy the resulting image to Cloud Run, inject database credentials from Secret Manager, and connect Cloud Run to Cloud SQL using a service account granted least-privilege access.
