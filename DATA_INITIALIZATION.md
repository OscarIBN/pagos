# Inicialización Automática de Datos

## 🚀 Descripción

El microservicio ahora incluye un sistema de inicialización automática de datos que se ejecuta cada vez que se inicia la aplicación.

## ✨ Características

### 🔄 Inicialización Inteligente
- **Detección automática**: Solo inserta datos si la tabla está vacía
- **Sin duplicados**: Evita insertar datos existentes
- **Orden de ejecución**: Se ejecuta después de que JPA esté completamente configurado

### 📊 Datos de Ejemplo (Perfil Principal)
- **Pizza Margherita** - $15.99
- **Hamburguesa Clásica** - $12.50
- **Ensalada César** - $8.75

### 🧪 Datos de Prueba (Perfil Test)
- **Pizza Test** - $10.00
- **Hamburguesa Test** - $8.50
- **Ensalada Test** - $6.00

## 🏗️ Arquitectura

### Clases Principales

#### `DataInitializer.java`
- **Propósito**: Inicializa datos en el perfil principal
- **Comportamiento**: Solo inserta si `comidaRepository.count() == 0`
- **Ubicación**: `src/main/java/com/ejercicio2/config/`

#### `TestDataInitializer.java`
- **Propósito**: Inicializa datos en el perfil de test
- **Comportamiento**: Siempre inserta datos frescos para testing
- **Anotación**: `@Profile("test")`

#### `DataInitializationConfig.java`
- **Propósito**: Configuración de orden de ejecución
- **Anotación**: `@Order(1)` para prioridad alta

## 🔧 Cómo Funciona

### 1. Inicio de la Aplicación
```
🚀 Configurando inicialización automática de datos...
```

### 2. Verificación de Datos
- La aplicación verifica si la tabla `comida` tiene registros
- Si está vacía, procede a insertar los datos de ejemplo

### 3. Inserción de Datos
```
✅ Datos de ejemplo insertados automáticamente:
   - Pizza Margherita - $15.99
   - Hamburguesa Clásica - $12.50
   - Ensalada César - $8.75
```

### 4. Verificación en Base de Datos
```sql
SELECT * FROM comida;
```

## 📝 Configuración

### application.yml
```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update  # Crea tablas automáticamente
```

### Perfiles
- **default**: Usa `DataInitializer`
- **test**: Usa `TestDataInitializer`

## 🧪 Testing

### Verificar Inicialización
```bash
# Ver datos en base principal
docker exec ejercicio2-postgres psql -U sa -d ejercicio2 -c "SELECT * FROM comida;"

# Ver datos en base de test
docker exec ejercicio2-postgres-test psql -U sa -d ejercicio2_test -c "SELECT * FROM comida;"
```

### Reiniciar para Probar
```bash
# Detener aplicación
Get-Process -Name "*java*" | Stop-Process -Force

# Limpiar datos
docker exec ejercicio2-postgres psql -U sa -d ejercicio2 -c "DELETE FROM comida;"

# Reiniciar aplicación
mvn spring-boot:run
```

## 🔍 Logs y Monitoreo

### Mensajes de Inicialización
- ✅ Confirmación de datos insertados
- 🚀 Configuración de inicialización
- 🧪 Datos de prueba (perfil test)

### Verificación de Estado
- La aplicación imprime en consola los datos insertados
- Los IDs se auto-incrementan automáticamente
- No hay duplicados en ejecuciones múltiples

## 🎯 Beneficios

1. **Desarrollo más rápido**: Datos de ejemplo siempre disponibles
2. **Testing consistente**: Entorno de prueba predecible
3. **Sin configuración manual**: Todo funciona automáticamente
4. **Flexibilidad**: Diferentes datos para diferentes perfiles
5. **Mantenimiento**: Fácil de modificar y extender

## 🚨 Consideraciones

- **Solo desarrollo**: Esta funcionalidad es para desarrollo/testing
- **Producción**: En producción, los datos deben insertarse manualmente o via scripts
- **Rendimiento**: La verificación es mínima y no afecta el rendimiento
- **Seguridad**: Los datos de ejemplo son públicos y no contienen información sensible
