# Manejo de Secrets y Configuración del Entorno

## Introducción

Este documento describe cómo se maneja la configuración del entorno y los secretos para la API de Comida, tanto en la etapa del pipeline CI/CD como en tiempo de ejecución en el clúster de Kubernetes.

## Arquitectura de Secrets

### 1. Tipos de Secretos

#### 1.1 Secretos de Base de Datos
- **Credenciales de PostgreSQL**: Usuario, contraseña y nombre de base de datos
- **Cadenas de conexión**: URLs de conexión a la base de datos
- **Certificados SSL**: Para conexiones seguras a la base de datos

#### 1.2 Secretos de OAuth2
- **Claves JWT**: Para la validación de tokens
- **Client Secrets**: Para la autenticación machine-to-machine
- **Certificados de firma**: Para la emisión de tokens

#### 1.3 Secretos de Infraestructura
- **Credenciales de Kubernetes**: Para el acceso al clúster
- **Credenciales de registro de contenedores**: Para pull/push de imágenes
- **Claves de API**: Para servicios externos

### 2. Almacenamiento de Secrets

#### 2.1 En Kubernetes
```yaml
apiVersion: v1
kind: Secret
metadata:
  name: postgres-secret
  namespace: ejercicio2-test
type: Opaque
data:
  username: cG9zdGdyZXM=  # base64 encoded
  password: cG9zdGdyZXM=  # base64 encoded
```

#### 2.2 En GitHub Actions
```yaml
env:
  DB_PASSWORD: ${{ secrets.DB_PASSWORD }}
  KUBE_CONFIG: ${{ secrets.KUBE_CONFIG }}
```

### 3. Flujo de Trabajo de Secrets

#### 3.1 Durante el Pipeline CI/CD

##### Fase de Testing
1. **Configuración de Base de Datos de Test**:
   - Se crea una base de datos PostgreSQL temporal
   - Las credenciales se generan automáticamente
   - Se usan variables de entorno del runner

2. **Variables de Entorno del Pipeline**:
   ```yaml
   env:
     SPRING_DATASOURCE_URL: jdbc:postgresql://localhost:5432/ejercicio2
     SPRING_DATASOURCE_USERNAME: postgres
     SPRING_DATASOURCE_PASSWORD: postgres
   ```

##### Fase de Build
1. **Autenticación con Registry**:
   - Se usa `GITHUB_TOKEN` para autenticarse con GitHub Container Registry
   - Las credenciales se manejan automáticamente por GitHub Actions

##### Fase de Deployment
1. **Configuración de Kubernetes**:
   - Se decodifican los secrets de configuración del clúster
   - Se aplican los manifests con la configuración apropiada

#### 3.2 En Tiempo de Ejecución

##### En Kubernetes
1. **Mapeo de Secrets a Pods**:
   ```yaml
   env:
   - name: SPRING_DATASOURCE_PASSWORD
     valueFrom:
       secretKeyRef:
         name: postgres-secret
         key: password
   ```

2. **Volúmenes de Secrets** (si es necesario):
   ```yaml
   volumes:
   - name: oauth2-certs
     secret:
       secretName: oauth2-certificates
   ```

### 4. Proveedores de Secrets

#### 4.1 GitHub Secrets
- **Uso**: Para almacenar credenciales del pipeline CI/CD
- **Acceso**: Solo durante la ejecución del workflow
- **Ejemplos**:
  - `KUBE_CONFIG_TEST`: Configuración del clúster de test
  - `KUBE_CONFIG_PROD`: Configuración del clúster de producción
  - `REGISTRY_CREDENTIALS`: Credenciales del registry de contenedores

#### 4.2 Kubernetes Secrets
- **Uso**: Para almacenar credenciales de la aplicación
- **Acceso**: Por los pods en tiempo de ejecución
- **Tipos**:
  - `Opaque`: Para datos genéricos (usuario/contraseña)
  - `kubernetes.io/tls`: Para certificados TLS
  - `kubernetes.io/dockerconfigjson`: Para credenciales de registry

#### 4.3 HashiCorp Vault (Recomendado para Producción)
- **Uso**: Para gestión centralizada de secrets
- **Características**:
  - Rotación automática de credenciales
  - Auditoría completa de acceso
  - Integración con Kubernetes
  - Encriptación en reposo y en tránsito

### 5. Rotación de Secrets

#### 5.1 Estrategia de Rotación
1. **Credenciales de Base de Datos**: Cada 90 días
2. **Certificados SSL**: Según la política del CA
3. **Tokens OAuth2**: Según la política de seguridad

#### 5.2 Proceso de Rotación
1. **Generación de nuevos secretos**
2. **Actualización en el sistema de gestión de secrets**
3. **Deployment gradual de la nueva configuración**
4. **Verificación de funcionamiento**
5. **Eliminación de secretos antiguos**

### 6. Seguridad y Cumplimiento

#### 6.1 Encriptación
- **En reposo**: Todos los secrets están encriptados
- **En tránsito**: Uso de TLS para todas las comunicaciones
- **Base64**: Solo para compatibilidad, no para seguridad

#### 6.2 Control de Acceso
- **Principio de menor privilegio**: Solo acceso necesario
- **Auditoría**: Log de todos los accesos a secrets
- **Separación de entornos**: Secrets diferentes para test/producción

#### 6.3 Cumplimiento
- **GDPR**: Minimización de datos personales
- **SOX**: Control de acceso a sistemas financieros
- **ISO 27001**: Gestión de seguridad de la información

### 7. Monitoreo y Alertas

#### 7.1 Métricas de Seguridad
- **Intentos de acceso fallidos**
- **Uso de secrets expirados**
- **Accesos fuera de horario**

#### 7.2 Alertas Automáticas
- **Secrets próximos a expirar**
- **Accesos no autorizados**
- **Fallos en la rotación automática**

### 8. Recuperación ante Desastres

#### 8.1 Backup de Secrets
- **Frecuencia**: Diaria
- **Retención**: 30 días
- **Ubicación**: Múltiples ubicaciones geográficas

#### 8.2 Plan de Recuperación
1. **Identificación del incidente**
2. **Evaluación del impacto**
3. **Activación del plan de recuperación**
4. **Restauración de secrets desde backup**
5. **Verificación de funcionamiento**
6. **Análisis post-incidente**

### 9. Mejores Prácticas

#### 9.1 Do's
- ✅ Usar secretos en lugar de hardcodear credenciales
- ✅ Rotar credenciales regularmente
- ✅ Usar diferentes secretos para cada entorno
- ✅ Implementar auditoría completa
- ✅ Usar encriptación en tránsito y en reposo

#### 9.2 Don'ts
- ❌ No almacenar secrets en el código fuente
- ❌ No usar la misma contraseña en múltiples entornos
- ❌ No compartir credenciales por canales no seguros
- ❌ No olvidar la rotación automática
- ❌ No ignorar las alertas de seguridad

### 10. Herramientas Recomendadas

#### 10.1 Gestión de Secrets
- **HashiCorp Vault**: Para entornos de producción
- **AWS Secrets Manager**: Si se usa AWS
- **Azure Key Vault**: Si se usa Azure
- **Google Secret Manager**: Si se usa GCP

#### 10.2 Monitoreo
- **Prometheus + Grafana**: Para métricas de seguridad
- **ELK Stack**: Para logs y auditoría
- **Falco**: Para detección de comportamientos anómalos

#### 10.3 CI/CD
- **GitHub Actions**: Para el pipeline principal
- **ArgoCD**: Para GitOps en Kubernetes
- **Flux**: Alternativa a ArgoCD

## Conclusión

El manejo adecuado de secrets es fundamental para la seguridad de la aplicación. Este documento proporciona una guía completa para implementar un sistema robusto de gestión de secretos que cumple con los estándares de seguridad modernos y las mejores prácticas de la industria.

