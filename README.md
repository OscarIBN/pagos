# API RESTful de Comida con OAuth2

## Descripción del Proyecto

Este proyecto implementa una API RESTful completa para la gestión de comidas, construida con Spring Boot 3.2, Java 21, Maven y PostgreSQL. La API incluye autenticación OAuth2 para protección de endpoints y está diseñada para ser desplegada en Kubernetes con estrategias de deployment avanzadas.

## Características Principales

- ✅ **API RESTful completa** con operaciones CRUD
- ✅ **Autenticación OAuth2** con client credentials
- ✅ **Base de datos PostgreSQL** con JPA/Hibernate
- ✅ **Tests unitarios** para todos los endpoints
- ✅ **Docker multi-stage** para imagen optimizada
- ✅ **Manifests Kubernetes** para entornos Test y Producción
- ✅ **Pipeline CI/CD** automatizado con GitHub Actions
- ✅ **Gestión de secrets** y configuración segura
- ✅ **Estrategias de deployment** para alta disponibilidad

## Stack Tecnológico

### Backend
- **Java 21** - Lenguaje de programación
- **Spring Boot 3.2** - Framework de aplicación
- **Spring Security** - Seguridad y autenticación
- **Spring Data JPA** - Persistencia de datos
- **PostgreSQL** - Base de datos principal
- **Maven** - Gestión de dependencias

### Infraestructura
- **Docker** - Contenedorización
- **Kubernetes** - Orquestación de contenedores
- **GitHub Actions** - CI/CD pipeline
- **Nginx Ingress** - Controlador de entrada

### Testing
- **JUnit 5** - Framework de testing
- **Spring Boot Test** - Testing de integración
- **TestContainers** - Testing con base de datos real
- **MockMvc** - Testing de endpoints REST

## Estructura del Proyecto

```
ejercicio2/
├── src/
│   ├── main/
│   │   ├── java/com/ejercicio2/
│   │   │   ├── ComidaApiApplication.java
│   │   │   ├── controller/
│   │   │   │   └── ComidaController.java
│   │   │   ├── service/
│   │   │   │   └── ComidaService.java
│   │   │   ├── repository/
│   │   │   │   └── ComidaRepository.java
│   │   │   ├── model/
│   │   │   │   └── Comida.java
│   │   │   ├── dto/
│   │   │   │   └── ComidaRequest.java
│   │   │   └── config/
│   │   │       └── SecurityConfig.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
│       ├── java/com/ejercicio2/
│       │   └── controller/
│       │       └── ComidaControllerTest.java
│       └── resources/
│           └── application-test.yml
├── k8s/
│   ├── test/
│   │   ├── namespace.yaml
│   │   ├── postgres-*.yaml
│   │   ├── app-*.yaml
│   │   └── ingress.yaml
│   └── prod/
│       ├── namespace.yaml
│       ├── postgres-*.yaml
│       ├── app-*.yaml
│       ├── ingress.yaml
│       └── hpa.yaml
├── docs/
│   ├── secrets-management.md
│   └── deployment-strategies.md
├── .github/workflows/
│   └── ci-cd.yml
├── Dockerfile
├── pom.xml
└── README.md
```

## Esquema de Base de Datos

### Tabla: Comida
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | BIGINT | Clave primaria, autoincremental |
| nombre | VARCHAR(255) | Nombre de la comida |
| precio | VARCHAR(255) | Precio de la comida |

## Endpoints de la API

### Base URL: `/api/v1/comidas`

| Método | Endpoint | Descripción | Scope Requerido |
|--------|----------|-------------|-----------------|
| GET | `/` | Obtener todas las comidas | `read` |
| GET | `/{id}` | Obtener comida por ID | `read` |
| POST | `/` | Crear nueva comida | `write` |
| PUT | `/{id}` | Actualizar comida existente | `write` |
| DELETE | `/{id}` | Eliminar comida | `write` |

### Ejemplo de Uso

#### Crear una comida
```bash
curl -X POST http://localhost:8090/api/v1/comidas \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <token>" \
  -d '{
    "nombre": "Pizza Margherita",
    "precio": "15.99"
  }'
```

#### Obtener todas las comidas
```bash
curl -X GET http://localhost:8090/api/v1/comidas \
  -H "Authorization: Bearer <token>"
```

## Documentación con Swagger/OpenAPI

La API incluye documentación interactiva generada automáticamente con Swagger/OpenAPI 3:

### Acceso a Swagger UI
- **URL**: `http://localhost:8090/swagger-ui.html`
- **Descripción**: Interfaz web interactiva para probar todos los endpoints de la API

### Acceso a OpenAPI JSON
- **URL**: `http://localhost:8090/api-docs`
- **Descripción**: Especificación OpenAPI en formato JSON para integración con herramientas externas

### Características de la Documentación
- ✅ **Endpoints documentados** con descripciones detalladas
- ✅ **Esquemas de datos** con ejemplos y validaciones
- ✅ **Códigos de respuesta** documentados para cada operación
- ✅ **Autenticación OAuth2** configurada para testing
- ✅ **Ejemplos de uso** para cada endpoint
- ✅ **Validaciones** y restricciones documentadas

## Configuración OAuth2

La API está configurada como un resource server que valida tokens JWT. Los scopes requeridos son:
- `read`: Para operaciones de lectura (GET)
- `write`: Para operaciones de escritura (POST, PUT, DELETE)

## 🐳 **Docker Compose y PostgreSQL**

### **Inicio Rápido**
```bash
# 1. Iniciar toda la infraestructura
docker-compose up -d

# 2. Verificar estado
docker-compose ps

# 3. Ver logs en tiempo real
docker-compose logs -f

# 4. Detener servicios
docker-compose down
```

### **Servicios Incluidos**
- **PostgreSQL Principal**: Puerto 5434, Base: `ejercicio2`
- **PostgreSQL Test**: Puerto 5433, Base: `ejercicio2_test`
- **Aplicación Spring Boot**: Puerto 8090

### **Comandos Útiles**
```bash
# Conectar a base principal
docker exec -it ejercicio2-postgres psql -U sa -d ejercicio2

# Conectar a base de test
docker exec -it ejercicio2-postgres-test psql -U sa -d ejercicio2_test

# Ver datos de ejemplo
docker exec ejercicio2-postgres psql -U sa -d ejercicio2 -c "SELECT * FROM comida;"

# Reiniciar solo PostgreSQL
docker-compose restart postgres
```

### **Volúmenes de Datos**
- **Persistencia**: Los datos se mantienen entre reinicios
- **Reset completo**: `docker-compose down -v` (⚠️ elimina todos los datos)
- **Backup**: Los volúmenes están en `./postgres_data/`

---

## Desarrollo Local

### Prerrequisitos
- Java 21 (Eclipse Temurin recomendado)
- Maven 3.9+
- Docker Desktop (para PostgreSQL)
- PostgreSQL 15+ (opcional, se incluye en Docker)

### Configuración de Base de Datos

#### 🐳 **Opción 1: Docker Compose (Recomendado)**

1. **Iniciar PostgreSQL con Docker**:
```bash
# Iniciar bases de datos
docker-compose up -d

# Verificar estado
docker-compose ps

# Ver logs
docker-compose logs postgres
```

2. **Configuración automática**:
- **Base principal**: `ejercicio2` en puerto `5434`
- **Base de test**: `ejercicio2_test` en puerto `5433`
- **Usuario**: `sa`
- **Contraseña**: `123456789`

#### 🖥️ **Opción 2: PostgreSQL Local**

1. **Crear base de datos**:
```sql
CREATE DATABASE ejercicio2;
CREATE USER sa WITH PASSWORD '123456789';
GRANT ALL PRIVILEGES ON DATABASE ejercicio2 TO sa;
```

2. **Configurar variables de entorno**:
```bash
export DB_USERNAME=sa
export DB_PASSWORD=123456789
```

### Ejecutar la Aplicación

1. **Clonar el repositorio**:
```bash
git clone <repository-url>
cd ejercicio2
```

2. **Compilar el proyecto**:
```bash
mvn clean compile
```

3. **Ejecutar tests**:
```bash
mvn test
```

4. **Ejecutar la aplicación**:
```bash
mvn spring-boot:run
```

La aplicación estará disponible en `http://localhost:8090`

### 🚀 **Inicialización Automática de Datos**

Al iniciar la aplicación, se insertan automáticamente 3 registros de ejemplo:

| Nombre | Precio |
|--------|--------|
| Pizza Margherita | $15.99 |
| Hamburguesa Clásica | $12.50 |
| Ensalada César | $8.75 |

**Características:**
- ✅ **Inserción inteligente**: Solo si la tabla está vacía
- ✅ **Sin duplicados**: Evita datos repetidos en reinicios
- ✅ **Logging detallado**: Confirma la inserción en consola
- ✅ **Perfiles separados**: Diferentes datos para desarrollo y testing

### Ejecutar con Docker

#### 🐳 **Aplicación Completa (Recomendado)**

1. **Iniciar toda la infraestructura**:
```bash
# Iniciar PostgreSQL y la aplicación
docker-compose up -d

# Ver estado de todos los servicios
docker-compose ps

# Ver logs de la aplicación
docker-compose logs -f app
```

2. **Configuración automática**:
- PostgreSQL se inicia automáticamente
- La aplicación se conecta automáticamente
- Los datos de ejemplo se insertan automáticamente

#### 🔧 **Solo Aplicación**

1. **Construir la imagen**:
```bash
docker build -t comida-api .
```

2. **Ejecutar el contenedor**:
```bash
docker run -p 8090:8090 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5434/ejercicio2 \
  -e SPRING_DATASOURCE_USERNAME=sa \
  -e SPRING_DATASOURCE_PASSWORD=123456789 \
  comida-api
```

## Testing

### 🧪 **Ejecutar Tests**

#### **Tests Unitarios**
```bash
mvn test
```

#### **Tests con Base de Datos Real**
```bash
# Asegurar que PostgreSQL esté corriendo
docker-compose up -d

# Ejecutar tests con perfil test
mvn test -Dspring.profiles.active=test
```

#### **Verificar Datos de Test**
```bash
# Conectar a base de test
docker exec -it ejercicio2-postgres-test psql -U sa -d ejercicio2_test -c "SELECT * FROM comida;"
```

**Datos de Test Automáticos:**
- **Pizza Test** - $10.00
- **Hamburguesa Test** - $8.50  
- **Ensalada Test** - $6.00

### Ejecutar Tests de Integración
```bash
mvn verify
```

### Cobertura de Tests
```bash
mvn jacoco:report
```

## Despliegue en Kubernetes

### Entorno de Test

1. **Aplicar manifests**:
```bash
kubectl apply -f k8s/test/
```

2. **Verificar el despliegue**:
```bash
kubectl get pods -n ejercicio2-test
kubectl get services -n ejercicio2-test
```

### Entorno de Producción

1. **Aplicar manifests**:
```bash
kubectl apply -f k8s/prod/
```

2. **Verificar el despliegue**:
```bash
kubectl get pods -n ejercicio2-prod
kubectl get services -n ejercicio2-prod
kubectl get hpa -n ejercicio2-prod
```

## Pipeline CI/CD

El pipeline automatizado incluye:

1. **Testing**: Ejecución de tests unitarios e integración
2. **Build**: Construcción de imagen Docker
3. **Deploy Test**: Despliegue automático en entorno de test
4. **Deploy Production**: Despliegue automático en producción (solo main branch)

### Triggers
- **Push a `develop`**: Despliegue automático en test
- **Push a `main`**: Despliegue automático en producción
- **Pull Request**: Solo ejecución de tests

## Monitoreo y Observabilidad

### Health Checks
- **Endpoint**: `/actuator/health`
- **Configuración**: Monitoreo automático en Kubernetes

### Métricas
- **Endpoint**: `/actuator/metrics`
- **Integración**: Prometheus + Grafana (configuración opcional)

### Logs
- **Nivel**: Configurable por entorno
- **Formato**: JSON estructurado
- **Agregación**: ELK Stack (configuración opcional)

### Documentación API
- **Swagger UI**: `/swagger-ui.html`
- **OpenAPI JSON**: `/api-docs`
- **Configuración**: Automática basada en anotaciones

## Seguridad

### OAuth2 Resource Server
- Validación de tokens JWT
- Scopes basados en autoridad
- Configuración de CORS

### Base de Datos
- Conexiones encriptadas (TLS)
- Credenciales gestionadas por Kubernetes Secrets
- Principio de menor privilegio

### Contenedores
- Usuario no-root
- Imagen base minimalista
- Escaneo de vulnerabilidades en CI/CD

## Escalabilidad

### Auto-scaling
- **HPA**: Escalado automático basado en CPU y memoria
- **Replicas**: Configuración por entorno
- **Recursos**: Límites y requests configurados

### Estrategias de Deployment
- **Test**: Rolling Update para desarrollo activo
- **Producción**: Blue-Green para alta disponibilidad
- **Rollback**: Automático en caso de problemas

## Troubleshooting

### 🚨 **Problemas Comunes**

#### **1. Problemas de Base de Datos**
```bash
# Verificar estado de PostgreSQL
docker-compose ps

# Ver logs de PostgreSQL
docker-compose logs postgres

# Conectar manualmente a la base
docker exec -it ejercicio2-postgres psql -U sa -d ejercicio2
```

#### **2. Puerto en Uso**
```bash
# Verificar puertos ocupados
netstat -an | findstr :5434
netstat -an | findstr :5433

# Detener servicios locales de PostgreSQL si es necesario
Get-Service -Name "*postgres*" | Stop-Service -Force
```

#### **3. Datos no se Inicializan**
```bash
# Verificar logs de la aplicación
docker-compose logs -f app

# Verificar datos en la base
docker exec ejercicio2-postgres psql -U sa -d ejercicio2 -c "SELECT COUNT(*) FROM comida;"

# Reiniciar aplicación
docker-compose restart app
```

#### 4. Error de Conexión a Base de Datos (Kubernetes)
```bash
# Verificar logs del pod
kubectl logs -n ejercicio2-test deployment/comida-api

# Verificar configuración de la base de datos
kubectl get configmap -n ejercicio2-test postgres-config -o yaml
```

#### 5. Error de Autenticación OAuth2 (Kubernetes)
```bash
# Verificar configuración de seguridad
kubectl get configmap -n ejercicio2-test comida-api-config -o yaml

# Verificar logs de Spring Security
kubectl logs -n ejercicio2-test deployment/comida-api | grep SECURITY
```

#### 6. Pods no Inician (Kubernetes)
```bash
# Verificar eventos del namespace
kubectl get events -n ejercicio2-test --sort-by='.lastTimestamp'

# Verificar descripción del pod
kubectl describe pod -n ejercicio2-test <pod-name>
```

## Contribución

### 🚀 **Flujo de Trabajo**
1. **Fork** del repositorio
2. **Branch** para nueva funcionalidad (`feature/nombre-funcionalidad`)
3. **Commit** con mensajes descriptivos
4. **Push** al branch
5. **Pull Request** a `develop`

### 🧪 **Antes de Contribuir**
```bash
# Asegurar que los tests pasen
mvn clean test

# Verificar cobertura de código
mvn jacoco:report

# Ejecutar tests de integración
mvn verify
```

### Estándares de Código
- **Java**: Google Java Style Guide
- **Tests**: Cobertura mínima del 80%
- **Documentación**: Javadoc para APIs públicas
- **Commits**: Conventional Commits

## Licencia

Este proyecto está bajo la licencia MIT. Ver el archivo `LICENSE` para más detalles.

## Contacto

Para preguntas o soporte:
- **Issues**: GitHub Issues
- **Discussions**: GitHub Discussions
- **Email**: [tu-email@ejemplo.com]

## Roadmap

### 🚀 **Versión 1.1**
- [x] **PostgreSQL configurado** con Docker Compose
- [x] **Inicialización automática de datos** al arrancar
- [x] **Documentación con OpenAPI/Swagger**
- [ ] Cache distribuido con Redis
- [ ] API de búsqueda avanzada

### 🔒 **Versión 1.2**
- [ ] Autenticación multi-factor
- [ ] Rate limiting
- [ ] Métricas personalizadas
- [ ] Logs estructurados con ELK Stack

### 🌐 **Versión 2.0**
- [ ] Microservicios
- [ ] Event-driven architecture
- [ ] GraphQL API
- [ ] Service mesh con Istio

---

## 📚 **Documentación Adicional**

### **Guías Específicas**
- **PostgreSQL**: [`POSTGRES_SETUP.md`](POSTGRES_SETUP.md) - Configuración detallada de base de datos
- **Inicialización de Datos**: [`DATA_INITIALIZATION.md`](DATA_INITIALIZATION.md) - Sistema automático de datos de ejemplo
- **Estrategias de Deployment**: [`docs/deployment-strategies.md`](docs/deployment-strategies.md) - Kubernetes y CI/CD
- **Gestión de Secrets**: [`docs/secrets-management.md`](docs/secrets-management.md) - Configuración segura

### **Archivos de Configuración**
- **Docker Compose**: [`docker-compose.yml`](docker-compose.yml) - Infraestructura completa
- **Aplicación**: [`src/main/resources/application.yml`](src/main/resources/application.yml) - Configuración Spring Boot
- **Test**: [`src/test/resources/application-test.yml`](src/test/resources/application-test.yml) - Configuración de pruebas

---

**Nota**: Este proyecto es un ejercicio técnico que demuestra las mejores prácticas en el desarrollo de APIs RESTful con Spring Boot, PostgreSQL con Docker Compose, y despliegue en Kubernetes.

