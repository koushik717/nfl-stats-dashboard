# Steelers Intelligence Platform

A production-grade NFL analytics platform that automatically ingests real-time game data, stores it in PostgreSQL, exposes a Java Spring Boot REST API, and displays it on a React dashboard with live charts.

## Features
- Real-time data ingestion via Python from public ESPN APIs
- Full relational PostgreSQL schema with complex views
- Spring Boot backend with JPA/Hibernate
- React + TypeScript frontend using Recharts for data visualization
- Fully containerized with Docker Compose

## Architecture
```
[ESPN API] --> [Python Ingestion] --> [PostgreSQL] --> [Java Spring Boot] --> [React TS Dashboard]
```

## How to Run

Requirements: Docker, Docker Compose

1. Clone the repository.
2. Run `docker-compose up -d --build`
3. Wait a few moments for the database to initialize and the ingestion script to run.
4. Access the frontend dashboard at `http://localhost:3000`
5. Access the API at `http://localhost:8080/api/teams`

## What's Next
- Real-time WebSocket updates for live scoring
- Player injury tracking dashboard
- Predictive analytics and draft recommendations
