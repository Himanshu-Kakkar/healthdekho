# HealthDekho — Insurance Management System

A full stack Java 21, Spring Boot 3.5.7, Spring Data JPA, PostgreSQL, Spring AI, React and Axios application covering the three supplied functional requirements: customer dashboard and policy discovery, AI policy recommendations, and insurance policy registration.

## Requirements

- Java 21 and Maven 3.9+
- Node.js 20+ and npm
- PostgreSQL 16+, or Docker Compose
- AWS Bedrock credentials for model-generated recommendation explanations

## Start PostgreSQL

From the project root, run `docker compose up -d`. Docker is not required if PostgreSQL is installed locally; create database `healthdekho`. Copy `.env.example` to `.env` and set `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` to match your database.

The compose file's local database credentials are `healthdekho` / `healthdekho`; set `spring.datasource.username` and `spring.datasource.password` in `.env` when using the included PostgreSQL container.

The backend seeds six active products plus a demo customer on startup. Hibernate validates the schema by default and does not create or alter tables. For a fresh local database only, set `spring.jpa.hibernate.ddl-auto=update` in `.env`; production deployments should use reviewed schema migrations and keep validation enabled.

If PostgreSQL reports `FATAL: role "healthdekho" does not exist`, create the app login from pgAdmin. Connect the Query Tool to the `healthdekho` database using your PostgreSQL administrator account and run this once:

```sql
CREATE ROLE healthdekho WITH LOGIN PASSWORD 'healthdekho';
GRANT ALL PRIVILEGES ON DATABASE healthdekho TO healthdekho;
GRANT USAGE, CREATE ON SCHEMA public TO healthdekho;
```

Set `spring.datasource.username` and `spring.datasource.password` in `.env` to the app role credentials. If you use a different database name, update the `GRANT ... ON DATABASE` target and `spring.datasource.url`.

## Start the backend

```sh
cd backend
mvn spring-boot:run
```

The REST API runs on `http://localhost:8080`. Demo login: `demo` / `HealthDekho123!`.

Recommendations use AWS Bedrock Converse. Copy the supplied properties template and enter your database and AWS credentials:

```sh
cp -n .env.example .env
# Edit .env and set spring.datasource.* and spring.ai.bedrock.aws.* values.
```

Spring Boot imports the repository-root `.env` when launched from either the project root or `backend` directory. The file uses canonical Spring property names so database and Bedrock settings bind correctly. The file is ignored by Git. In production, inject these values through the deployment platform's secret manager instead of storing a `.env` file. AWS credentials need Bedrock model invocation permissions in the configured region; an IAM role is preferable to long-lived access keys where available.

Configure `spring.ai.bedrock.converse.chat.options.model` to a chat model enabled for your AWS account and region. For HTTPS production deployments, set `server.servlet.session.cookie.secure=true`; it is false in the local HTTP template. `app.ai.embedding-model` is reserved for a future embedding feature; the current application does not call an embedding model. Production schema handling defaults to Hibernate validation (`spring.jpa.hibernate.ddl-auto=validate`); apply database schema migrations before deploying.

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
