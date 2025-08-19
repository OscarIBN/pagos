# Estrategias de Deployment

## Introducción

Este documento describe las estrategias de despliegue más adecuadas para el proyecto de la API de Comida, con especial énfasis en la consistencia y uptime del entorno de producción.

## Estrategias de Deployment Disponibles

### 1. Rolling Update (Actualización Gradual)

#### 1.1 Descripción
La estrategia de Rolling Update actualiza los pods de forma gradual, reemplazando uno por uno mientras mantiene la aplicación disponible.

#### 1.2 Configuración en Kubernetes
```yaml
spec:
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1        # Máximo número de pods adicionales
      maxUnavailable: 0  # Cero pods no disponibles durante el update
```

#### 1.3 Ventajas
- ✅ **Alta disponibilidad**: La aplicación permanece disponible durante el deployment
- ✅ **Rollback rápido**: Fácil reversión en caso de problemas
- ✅ **Monitoreo gradual**: Permite verificar la salud de cada pod nuevo
- ✅ **Sin tiempo de inactividad**: Los usuarios no experimentan interrupciones

#### 1.4 Desventajas
- ❌ **Uso de recursos**: Requiere recursos adicionales durante el update
- ❌ **Complejidad**: Mayor complejidad en la configuración
- ❌ **Dependencias**: Requiere que la nueva versión sea compatible con la anterior

#### 1.5 Casos de Uso
- **Entornos de producción** donde el uptime es crítico
- **Aplicaciones con estado** que requieren migración gradual
- **Deployments frecuentes** con bajo riesgo

### 2. Blue-Green Deployment

#### 2.1 Descripción
Esta estrategia mantiene dos entornos completos (Blue y Green) y cambia el tráfico de uno a otro instantáneamente.

#### 2.2 Implementación
```yaml
# Blue Environment (Current)
apiVersion: apps/v1
kind: Deployment
metadata:
  name: comida-api-blue
  labels:
    app: comida-api
    version: blue
spec:
  replicas: 3
  selector:
    matchLabels:
      app: comida-api
      version: blue
  template:
    metadata:
      labels:
        app: comida-api
        version: blue

# Green Environment (New)
apiVersion: apps/v1
kind: Deployment
metadata:
  name: comida-api-green
  labels:
    app: comida-api
    version: green
spec:
  replicas: 3
  selector:
    matchLabels:
      app: comida-api
      version: green
  template:
    metadata:
      labels:
        app: comida-api
        version: green
```

#### 2.3 Ventajas
- ✅ **Cambio instantáneo**: Sin tiempo de inactividad
- ✅ **Rollback inmediato**: Cambio instantáneo a la versión anterior
- ✅ **Testing completo**: Permite testing completo antes del switch
- ✅ **Sin dependencias**: No requiere compatibilidad entre versiones

#### 2.4 Desventajas
- ❌ **Doble recursos**: Requiere el doble de recursos durante el deployment
- ❌ **Complejidad de estado**: Difícil manejo de bases de datos con estado
- ❌ **Costo**: Mayor costo operacional
- ❌ **Sincronización**: Requiere sincronización de datos entre entornos

#### 2.5 Casos de Uso
- **Aplicaciones críticas** donde el tiempo de inactividad es inaceptable
- **Deployments con cambios importantes** que requieren testing completo
- **Entornos con presupuesto amplio** para recursos

### 3. Canary Deployment

#### 3.1 Descripción
La estrategia Canary despliega una nueva versión a un pequeño porcentaje de usuarios para validar la funcionalidad antes del despliegue completo.

#### 3.2 Implementación con Istio
```yaml
apiVersion: networking.istio.io/v1alpha3
kind: VirtualService
metadata:
  name: comida-api-vs
spec:
  hosts:
  - comida-api.ejercicio2.com
  http:
  - route:
    - destination:
        host: comida-api
        subset: stable
      weight: 90
    - destination:
        host: comida-api
        subset: canary
      weight: 10
---
apiVersion: networking.istio.io/v1alpha3
kind: DestinationRule
metadata:
  name: comida-api-dr
spec:
  host: comida-api
  subsets:
  - name: stable
    labels:
      version: v1
  - name: canary
    labels:
      version: v2
```

#### 3.3 Ventajas
- ✅ **Validación gradual**: Permite validar la nueva versión con usuarios reales
- ✅ **Rollback rápido**: Fácil reversión si se detectan problemas
- ✅ **Monitoreo detallado**: Permite comparar métricas entre versiones
- ✅ **Riesgo controlado**: Limita el impacto de problemas

#### 3.4 Desventajas
- ❌ **Complejidad**: Requiere herramientas adicionales (Istio, Linkerd)
- ❌ **Testing limitado**: Solo un subconjunto de usuarios prueba la nueva versión
- ❌ **Configuración compleja**: Requiere configuración de routing avanzado

#### 3.5 Casos de Uso
- **Aplicaciones con muchos usuarios** donde se requiere validación gradual
- **Deployments con cambios de UI/UX** que requieren feedback de usuarios
- **Entornos donde la estabilidad es crítica**

### 4. Recreate Deployment

#### 4.1 Descripción
Esta estrategia elimina todos los pods existentes y crea nuevos pods con la nueva versión.

#### 4.2 Configuración
```yaml
spec:
  strategy:
    type: Recreate
```

#### 4.3 Ventajas
- ✅ **Simplicidad**: Fácil de implementar y entender
- ✅ **Consistencia**: Garantiza que todos los pods usen la misma versión
- ✅ **Sin dependencias**: No requiere compatibilidad entre versiones

#### 4.4 Desventajas
- ❌ **Tiempo de inactividad**: La aplicación no está disponible durante el deployment
- ❌ **Riesgo alto**: Si falla, toda la aplicación queda inaccesible
- ❌ **No escalable**: No es adecuado para aplicaciones con alta disponibilidad

#### 4.5 Casos de Uso
- **Aplicaciones de desarrollo** donde el tiempo de inactividad es aceptable
- **Deployments nocturnos** con bajo tráfico
- **Aplicaciones simples** sin requisitos de alta disponibilidad

## Estrategia Recomendada para el Proyecto

### 1. Entorno de Test

#### 1.1 Estrategia: Rolling Update
```yaml
spec:
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1
      maxUnavailable: 0
```

#### 1.2 Justificación
- **Desarrollo activo**: Permite deployments frecuentes sin interrupciones
- **Testing continuo**: Facilita la integración continua
- **Recursos limitados**: No requiere duplicación de recursos
- **Rollback rápido**: Permite revertir cambios problemáticos rápidamente

### 2. Entorno de Producción

#### 2.1 Estrategia: Blue-Green Deployment
```yaml
# Configuración para Blue-Green
spec:
  replicas: 3
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1
      maxUnavailable: 0
```

#### 2.2 Justificación
- **Alta disponibilidad**: Garantiza uptime del 99.9%+
- **Rollback inmediato**: Permite revertir problemas instantáneamente
- **Testing completo**: Validación completa antes del switch
- **Sin dependencias**: No requiere compatibilidad entre versiones

#### 2.3 Implementación Gradual
1. **Fase 1**: Implementar Rolling Update con monitoreo robusto
2. **Fase 2**: Migrar a Blue-Green para deployments críticos
3. **Fase 3**: Implementar Canary para validaciones de usuario

## Configuración de Alta Disponibilidad

### 1. Replicas y Distribución

#### 1.1 Entorno de Test
```yaml
spec:
  replicas: 2
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1
      maxUnavailable: 0
```

#### 1.2 Entorno de Producción
```yaml
spec:
  replicas: 3
  strategy:
    type: RollingUpdate
    rollingUpdate:
      maxSurge: 1
      maxUnavailable: 0
```

### 2. Health Checks

#### 2.1 Liveness Probe
```yaml
livenessProbe:
  httpGet:
    path: /actuator/health
    port: 8080
  initialDelaySeconds: 60
  periodSeconds: 30
  timeoutSeconds: 5
  failureThreshold: 3
```

#### 2.2 Readiness Probe
```yaml
readinessProbe:
  httpGet:
    path: /actuator/health
    port: 8080
  initialDelaySeconds: 30
  periodSeconds: 10
  timeoutSeconds: 5
  failureThreshold: 3
```

### 3. Auto-scaling

#### 3.1 Horizontal Pod Autoscaler (Producción)
```yaml
apiVersion: autoscaling/v2
kind: HorizontalPodAutoscaler
metadata:
  name: comida-api-hpa
spec:
  scaleTargetRef:
    apiVersion: apps/v1
    kind: Deployment
    name: comida-api
  minReplicas: 3
  maxReplicas: 10
  metrics:
  - type: Resource
    resource:
      name: cpu
      target:
        type: Utilization
        averageUtilization: 70
```

## Monitoreo y Observabilidad

### 1. Métricas de Deployment

#### 1.1 Métricas de Disponibilidad
- **Uptime**: Objetivo 99.9%+
- **Response Time**: P95 < 500ms
- **Error Rate**: < 0.1%

#### 1.2 Métricas de Deployment
- **Deployment Time**: < 5 minutos
- **Rollback Time**: < 2 minutos
- **Success Rate**: > 95%

### 2. Alertas y Notificaciones

#### 2.1 Alertas Críticas
- **Aplicación no disponible**
- **Deployment fallido**
- **Rollback automático activado**

#### 2.2 Alertas de Advertencia
- **Deployment lento**
- **Métricas degradadas**
- **Recursos próximos al límite**

## Plan de Contingencia

### 1. Rollback Automático

#### 1.1 Condiciones de Rollback
- **Health check fallido** por más de 3 intentos
- **Error rate** superior al 5%
- **Response time** superior al 2s

#### 1.2 Proceso de Rollback
1. **Detección automática** del problema
2. **Notificación** al equipo de DevOps
3. **Rollback automático** a la versión anterior
4. **Verificación** de la estabilidad
5. **Análisis** de la causa raíz

### 2. Escalado de Emergencia

#### 2.1 Escalado Manual
```bash
kubectl scale deployment comida-api --replicas=5 -n ejercicio2-prod
```

#### 2.2 Escalado Automático
- **CPU > 80%** durante 5 minutos
- **Memory > 85%** durante 3 minutos
- **Error rate > 10%** durante 2 minutos

## Mejores Prácticas

### 1. Preparación del Deployment

#### 1.1 Checklist Pre-deployment
- [ ] **Tests completos** ejecutados exitosamente
- [ ] **Health checks** configurados correctamente
- [ ] **Monitoreo** activo y configurado
- [ ] **Rollback plan** preparado y probado
- [ ] **Equipo de respuesta** notificado

#### 1.2 Checklist Durante Deployment
- [ ] **Monitoreo activo** de métricas clave
- [ ] **Verificación gradual** de cada pod
- [ ] **Testing de funcionalidad** crítica
- [ ] **Documentación** de cualquier problema

### 2. Post-deployment

#### 2.1 Verificación
- [ ] **Health checks** pasando correctamente
- [ ] **Métricas** dentro de rangos normales
- [ ] **Funcionalidad** crítica verificada
- [ ] **Logs** sin errores críticos

#### 2.2 Monitoreo Continuo
- [ ] **Métricas de rendimiento** monitoreadas
- [ ] **Alertas** configuradas y funcionando
- [ ] **Backup** de configuración exitosa
- [ ] **Documentación** actualizada

## Conclusión

Para el proyecto de la API de Comida, se recomienda implementar una estrategia híbrida:

1. **Entorno de Test**: Rolling Update para deployments frecuentes y desarrollo activo
2. **Entorno de Producción**: Blue-Green Deployment para máxima disponibilidad y rollback inmediato
3. **Evolución futura**: Canary Deployment para validaciones de usuario y testing gradual

Esta estrategia garantiza:
- **Alta disponibilidad** en producción (99.9%+ uptime)
- **Desarrollo eficiente** en entornos de test
- **Rollback rápido** en caso de problemas
- **Escalabilidad** para futuras necesidades
- **Monitoreo robusto** para detectar problemas temprano

La implementación debe ser gradual, comenzando con Rolling Update y evolucionando hacia estrategias más avanzadas según las necesidades del proyecto y la madurez del equipo de DevOps.

