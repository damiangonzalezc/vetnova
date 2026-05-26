# Microservicio: Reportes - VetNova

## Descripción
Microservicio de generación y gestión de reportes para el sistema VetNova. Gestiona tres tipos de reportes: Atención, Venta y Stock.

## Configuración Spring Boot
- **Spring Boot:** 3.5.3
- **Java:** 21
- **Puerto:** 8085
- **Base de datos:** MySQL → `vetnova_reportes_db`

## Estructura del proyecto

```
reportes/
└── src/main/java/com/vetnova/reportes/
    ├── ReportesApplication.java
    ├── Reporte/
    │   ├── Model/        → Reporte.java
    │   ├── Repository/   → ReporteRepository.java
    │   ├── Service/      → ReporteService.java
    │   └── Controller/   → ReporteController.java
    ├── ReporteAtencion/
    │   ├── Model/        → ReporteAtencion.java
    │   ├── Repository/   → ReporteAtencionRepository.java
    │   ├── Service/      → ReporteAtencionService.java
    │   └── Controller/   → ReporteAtencionController.java
    ├── ReporteVenta/
    │   ├── Model/        → ReporteVenta.java
    │   ├── Repository/   → ReporteVentaRepository.java
    │   ├── Service/      → ReporteVentaService.java
    │   └── Controller/   → ReporteVentaController.java
    └── ReporteStock/
        ├── Model/        → ReporteStock.java
        ├── Repository/   → ReporteStockRepository.java
        ├── Service/      → ReporteStockService.java
        └── Controller/   → ReporteStockController.java
```

## Pasos para ejecutar

1. **Crear la base de datos en MySQL:**
```sql
CREATE DATABASE vetnova_reportes_db;
```

2. **Configurar credenciales** en `src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=TU_CONTRASEÑA
```

3. **Ejecutar el proyecto:**
```bash
./mvnw spring-boot:run
```

## Endpoints disponibles

### Reporte (base)
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/v1/reportes` | Listar todos |
| GET | `/api/v1/reportes/{id}` | Obtener por ID |
| GET | `/api/v1/reportes/sucursal/{sucursal}` | Filtrar por sucursal |
| GET | `/api/v1/reportes/tipo/{tipo}` | Filtrar por tipo |
| POST | `/api/v1/reportes` | Crear reporte |
| PUT | `/api/v1/reportes/{id}` | Actualizar reporte |
| DELETE | `/api/v1/reportes/{id}` | Eliminar reporte |

### ReporteAtencion
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/v1/reportes-atencion` | Listar todos |
| GET | `/api/v1/reportes-atencion/{id}` | Obtener por ID |
| GET | `/api/v1/reportes-atencion/reporte/{reporteId}` | Por ID de reporte |
| POST | `/api/v1/reportes-atencion` | Crear |
| PUT | `/api/v1/reportes-atencion/{id}` | Actualizar |
| DELETE | `/api/v1/reportes-atencion/{id}` | Eliminar |

### ReporteVenta
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/v1/reportes-venta` | Listar todos |
| GET | `/api/v1/reportes-venta/{id}` | Obtener por ID |
| GET | `/api/v1/reportes-venta/reporte/{reporteId}` | Por ID de reporte |
| POST | `/api/v1/reportes-venta` | Crear |
| PUT | `/api/v1/reportes-venta/{id}` | Actualizar |
| DELETE | `/api/v1/reportes-venta/{id}` | Eliminar |

### ReporteStock
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/v1/reportes-stock` | Listar todos |
| GET | `/api/v1/reportes-stock/{id}` | Obtener por ID |
| GET | `/api/v1/reportes-stock/reporte/{reporteId}` | Por ID de reporte |
| POST | `/api/v1/reportes-stock` | Crear |
| PUT | `/api/v1/reportes-stock/{id}` | Actualizar |
| DELETE | `/api/v1/reportes-stock/{id}` | Eliminar |

## Swagger UI
Disponible en: http://localhost:8085/swagger-ui.html
