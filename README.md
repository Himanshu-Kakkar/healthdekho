# HealthDekho — Insurance Management System

A full stack Java 21, Spring Boot 3.5.7, Spring Data JPA, PostgreSQL, Spring AI, React and Axios application covering the three supplied functional requirements: customer dashboard and policy discovery, AI policy recommendations, and insurance policy registration.

## Requirements

- Java 21 and Maven 3.9+
- Node.js 20+ and npm
- PostgreSQL 16+, or Docker Compose
- Optional: an OpenAI API key for model-generated explanations

## Start PostgreSQL

From the project root, run `docker compose up -d`. Docker is not required if PostgreSQL is installed locally; create database `healthdekho` and use the default credentials below, or override them with environment variables.

| Setting | Default |
|---|---|
| Database URL | `jdbc:postgresql://localhost:5432/healthdekho` |
| Database username | `healthdekho` |
| Database password | `healthdekho` |

The backend creates the tables with Hibernate and seeds six active products plus a demo customer on first startup. Hibernate uses `ddl-auto=update` for local development.

If PostgreSQL reports `FATAL: role "healthdekho" does not exist`, create the app login from pgAdmin. Connect the Query Tool to the `healthdekho` database using your PostgreSQL administrator account and run this once:

```sql
CREATE ROLE healthdekho WITH LOGIN PASSWORD 'healthdekho';
GRANT ALL PRIVILEGES ON DATABASE healthdekho TO healthdekho;
GRANT USAGE, CREATE ON SCHEMA public TO healthdekho;
```

The app role and password above match the backend defaults. If you use a different database name, update the `GRANT ... ON DATABASE` target and `DATABASE_URL`.

## Start the backend

```sh
cd backend
mvn spring-boot:run
```

The REST API runs on `http://localhost:8080`. Demo login: `demo` / `HealthDekho123!`.

By default, Spring AI connects to Ollama at `http://localhost:11434/v1` and uses `qwen3.5:2b`. Install and start Ollama, then pull the model once:

```sh
ollama pull qwen3.5:2b
```

The recommendation code uses Spring AI's `ChatClient` through the OpenAI-compatible endpoint, so the same application code can use Ollama or OpenAI. Ollama does not require an API key; the default `ollama` value is just the compatibility client's placeholder. For OpenAI, set its key, base URL, and model before starting the backend:

```sh
export OPENAI_API_KEY=your-key
export OPENAI_BASE_URL=https://api.openai.com
export OPENAI_MODEL=gpt-4o-mini
```

Optional backend settings: `DATABASE_URL`, `DATABASE_USERNAME`, `DATABASE_PASSWORD`, `OPENAI_API_KEY`, `OPENAI_BASE_URL`, `OPENAI_MODEL`, and `AI_ENABLED` (defaults to enabled). To use Ollama running on another machine, set `OPENAI_BASE_URL` to that machine's Ollama OpenAI-compatible `/v1` URL.

The database must already exist. On startup, Hibernate's `ddl-auto: update` creates missing tables and updates the local development schema without dropping existing tables or rows. The default database name is `healthdekho`; if your pgAdmin database has a different exact name, set `DATABASE_URL` accordingly, for example `jdbc:postgresql://localhost:5432/your_database_name`. Database credentials can be set with `DATABASE_USERNAME` and `DATABASE_PASSWORD`.

## Start the frontend

In a second terminal:

```sh
cd frontend
npm install
npm run dev
```

Open `http://localhost:5173`. Axios sends the session cookie to the backend. Set `VITE_API_URL` only when the backend API uses a different origin.

## Features

- Spring Security authenticated customer sessions and customer-scoped API queries
- Customer dashboard with registered policies, cover totals, and upcoming installments
- Available product discovery that excludes products already registered by the customer
- Spring AI recommendations saved in PostgreSQL and constrained to eligible active database products
- Policy registration with customer details, age eligibility, duplicate prevention, maturity date, total premium, and installment schedule
- Customer policy search and premium schedule/payment history
- Local demo data and responsive React interface

## Project layout

```text
backend/   Spring Boot MVC application, entities, repositories, services, controllers
frontend/  React + Vite application and Axios API client
docker-compose.yml
```
