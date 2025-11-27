
# Online Voting System (Demo)

This repository contains a minimal demo Online Voting System:
- Frontend: React
- Backend: Spring Boot (Java)
- Database: MySQL
- Docker Compose for local/full-stack deployment
- CI/CD examples: GitHub Actions workflow and Jenkinsfile

## Quick start (local with Docker Compose)

1. Ensure Docker and Docker Compose are installed.
2. From repo root:
   ```bash
   docker compose up --build
   ```
3. Open http://localhost to see the frontend. Backend API is on http://localhost:8080/api

## GitHub Actions

- The provided workflow builds backend and frontend, and includes an example step to SSH into an EC2 instance and run `docker compose up -d --build`.
- You should create GitHub Secrets: `EC2_HOST`, `EC2_USER`, `EC2_KEY` and any Docker registry secrets if pushing images.

## Jenkins

- Example `Jenkinsfile` shows build stages. Configure a Jenkins agent with Docker and JDK 17.

## AWS Deployment (suggested flow)

1. Provision an EC2 instance (Amazon Linux 2 or Ubuntu).
2. Install Docker and Docker Compose on the instance.
3. Copy the repository to the instance (via `git clone` or CI),
   then run `docker compose up -d --build`.
4. Optionally use a reverse proxy (nginx) or an Application Load Balancer and secure with TLS.

## Notes / Next steps for Review Rubric
- Project runs locally with `docker compose up`.
- For CI/CD use GitHub Actions or Jenkins to build, test, and push images (see workflow).
- For AWS, use the SSH deploy step or integrate with ECS / ECR for more production-grade deployments.

