# Prices API

## Descripción General

Este proyecto implementa un servicio REST para consultar el **precio aplicable de un producto** de una marca en una
fecha determinada. El enunciado del ejercicio se puede ver en `TestJava2024.txt`.

La aplicación se ha diseñado siguiendo principios de **arquitectura hexagonal** y un enfoque **API-First** con OpenAPI
3.0.3, priorizando la independencia entre capas y la claridad del dominio.

---

## Arquitectura

El proyecto está dividido en **cinco submódulos Maven**, cada uno alineado con las capas de la arquitectura hexagonal:

| Módulo             | Responsabilidad principal                                                                                                                                                                                                            |
|--------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **domain**         | Contiene las entidades de dominio y la lógica de negocio pura, incluyendo modelos, servicios y excepciones del dominio.                                                                                                              |
| **application**    | Orquesta la interacción entre el dominio y las capas externas, sin incluir lógica de negocio de dominio. Además contiene los casos de uso y los puertos (interfaces) que definen los contratos de entrada y salida de la aplicación. |
| **infrastructure** | Contiene las implementaciones concretas de los puertos, incluyendo el acceso a los datos mediante JPA.                                                                                                                               |
| **api-rest**       | Expone la API REST generada desde el contrato OpenAPI. Contiene los controladores y DTOs.                                                                                                                                            |
| **boot**           | Es el encargado de ensamblar el sistema completo, configura el contexto de Spring Boot, inicializa la base de datos H2 y ejecuta los tests de integración.                                                                           |

---

## Base de Datos

La aplicación utiliza **H2 en memoria**, lo que facilita el despliegue y las pruebas sin necesidad de un servidor
externo.  
El esquema y los datos de ejemplo se crean automáticamente a partir del script `data.sql`, ubicado en
`src/main/resources` del módulo `boot`.

- **Creación automática:** al iniciar la aplicación
- **Eliminación:** al detener la aplicación
- **Finalidad:** reproducir el escenario de la tabla `PRICES` del enunciado de la prueba técnica

---

## Enfoque API-First

La API REST se ha diseñado a partir de un **contrato OpenAPI (3.0.3)**.  
A partir de dicho contrato, se generan automáticamente:

- La interfaz `PricesApi`
- Los DTOs de entrada y salida (`PriceResponseDto`, `ApiErrorResponse`, etc.)

Esto garantiza que la implementación esté completamente alineada con la especificación y facilita la validación
automática.

La definición de la api se puede encontrar en el fichero `prices-api.yml`, ubicado en `src/main/resources` del módulo
`api-rest`

---

## Tests

Se han implementado diferentes tipos de pruebas:

### 🔹 Tests Unitarios

Se han realizado sobre componentes aislados como repositorios, controladores y mapeadores.  
Utilizan:

- **JUnit**
- **Mockito**
- **Instancio** (para generación automática de datos de prueba)

### 🔹 Tests de Integración

Validan el comportamiento real de los endpoints REST utilizando:

- `@SpringBootTest`
- `@Transactional`
- `@AutoConfigureMockMvc`

Estas pruebas verifican la correcta ejecución del flujo completo de la aplicación contra una base de datos H2 en
memoria, que se inicializa mediante el script data.sql incluido en el módulo boot, tal y como se solicitaba en el
enunciado de la prueba técnica.

---

## Ejecución del Proyecto

1. **Compilación completa del proyecto:**
   ```bash
   mvn clean install

2. **Ejecutar desde el módulo de arranque:**
   ```bash
   cd boot
   mvn spring-boot:run
