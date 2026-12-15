# AutoLoc Monitoring Documentation

## Architecture
Spring Boot Actuator exposes application metrics.
Prometheus collects metrics every 5 seconds.
Grafana displays the collected metrics.
Prometheus and Grafana run using Docker Compose.

## Dashboard Metrics
- JVM Memory Used
- CPU Usage
- HTTP Request Rate
- Live Threads

## Verification
- Application health: UP
- MySQL database: UP
- Prometheus target: UP
- Grafana connection: Successful
- All four dashboard metrics: Verified

## Issue Resolved
Docker Desktop was initially paused.
After resuming Docker, both monitoring containers
started successfully.

## Configuration
AutoLoc runs on port 9797.
Prometheus runs on port 9090.
Grafana runs on port 3000.
