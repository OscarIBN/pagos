# PostgreSQL Setup Guide

## Configuration Details

- **Username**: `sa`
- **Password**: `123456789`
- **Database**: `ejercicio2`
- **Port**: `5434` (main), `5433` (test)

## Quick Start with Docker Compose

### 1. Start PostgreSQL Services

```bash
# Start both main and test databases
docker-compose up -d

# Check status
docker-compose ps

# View logs
docker-compose logs postgres
```

### 2. Verify Connection

```bash
# Connect to main database
docker exec -it ejercicio2-postgres psql -U sa -d ejercicio2

# Connect to test database
docker exec -it ejercicio2-postgres-test psql -U sa -d ejercicio2_test
```

### 3. Stop Services

```bash
# Stop all services
docker-compose down

# Stop and remove volumes (WARNING: This will delete all data)
docker-compose down -v
```

## Manual PostgreSQL Installation

If you prefer to install PostgreSQL manually:

### Windows
1. Download from: https://www.postgresql.org/download/windows/
2. Install with username: `sa`, password: `123456789`
3. Create database: `ejercicio2`

### macOS
```bash
# Using Homebrew
brew install postgresql
brew services start postgresql

# Create user and database
createuser -s sa
createdb -O sa ejercicio2
psql -U sa -d ejercicio2 -c "ALTER USER sa PASSWORD '123456789';"
```

### Linux (Ubuntu/Debian)
```bash
sudo apt update
sudo apt install postgresql postgresql-contrib

# Switch to postgres user
sudo -u postgres psql

# Create user and database
CREATE USER sa WITH SUPERUSER PASSWORD '123456789';
CREATE DATABASE ejercicio2 OWNER sa;
\q
```

## Application Configuration

The application is configured to use PostgreSQL with the following settings:

### Main Application (`application.yml`)
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5434/ejercicio2
    username: sa
    password: 123456789
    driver-class-name: org.postgresql.Driver
```

### Test Configuration (`application-test.yml`)
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5433/ejercicio2_test
    username: sa
    password: 123456789
    driver-class-name: org.postgresql.Driver
```

## Database Schema

The application uses JPA with `hibernate.ddl-auto: update`, which means:
- Tables are created automatically based on your entity classes
- Schema changes are applied automatically
- No manual SQL scripts needed for basic setup

## Automatic Data Initialization

The application automatically inserts sample data on startup:
- **Main Profile**: Inserts 3 sample food items if the database is empty
- **Test Profile**: Always inserts fresh test data for consistent testing
- **Smart Detection**: Only inserts data if the table is empty (prevents duplicates)

## Troubleshooting

### Connection Issues
1. Verify PostgreSQL is running: `docker-compose ps`
2. Check port availability: `netstat -an | grep 5432`
3. Verify credentials in application.yml

### Permission Issues
```sql
-- Run in psql if you encounter permission errors
GRANT ALL PRIVILEGES ON DATABASE ejercicio2 TO sa;
GRANT ALL PRIVILEGES ON SCHEMA public TO sa;
```

### Reset Database
```bash
# Stop and remove containers with volumes
docker-compose down -v

# Start fresh
docker-compose up -d
```

## Health Checks

The application includes health check endpoints:
- Main health: `http://localhost:8090/actuator/health`
- Database health is included in the main health check

## Security Notes

⚠️ **Important**: These credentials are for development only. In production:
- Use strong, unique passwords
- Store credentials in environment variables or secrets
- Use connection pooling and SSL
- Implement proper access controls
