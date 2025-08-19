-- Initialize database for ejercicio2
-- This script runs when the PostgreSQL container starts for the first time

-- Create the database if it doesn't exist (this is handled by POSTGRES_DB environment variable)
-- But we can add any additional setup here

-- Create tables if they don't exist (Spring Boot JPA will handle this with ddl-auto: update)
-- But we can add any initial data or custom setup here

-- Example: Create a sequence for auto-incrementing IDs if needed
-- CREATE SEQUENCE IF NOT EXISTS comida_id_seq;

-- Sample data will be inserted automatically by Spring Boot DataInitializer
-- No need to insert data here as it's handled by the application

-- Grant necessary permissions
GRANT ALL PRIVILEGES ON DATABASE ejercicio2 TO sa;
GRANT ALL PRIVILEGES ON SCHEMA public TO sa;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO sa;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO sa;
