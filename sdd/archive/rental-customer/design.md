---
id: rental-customer
status: approved
---

# Cliente del alquiler

## Resumen

Se amplía el alta existente de alquileres: `RentalRequest` recibe y valida el nombre y el documento del cliente, `RentalMapper` los copia a la entidad `Rental` y `RentalResponse` los devuelve. Una migración agrega ambas columnas a `rental`; `RentalController` y `RentalService` conservan su flujo actual, y `GlobalExceptionHandler` transforma los errores de validación en respuestas 400 con `ProblemDetail`.

## Endpoints

| Método | Ruta | Recibe | Devuelve |
|--------|------|--------|----------|
| POST | `/api/v1/rentals` | `RentalRequest` | `RentalResponse` |

## Modelo de datos

- **Tabla:** `rental`.
  - **Columnas:**
    - `customer_name VARCHAR(100)`: nombre del cliente; admite `NULL` para conservar los alquileres anteriores a este cambio.
    - `customer_document VARCHAR(20)`: documento del cliente; admite `NULL` para conservar los alquileres anteriores a este cambio.
- **Migración:** `V3__add_customer_to_rental.sql`; agrega las dos columnas sin completar datos ni agregar restricciones `NOT NULL`. Los alquileres nuevos reciben ambos valores porque el request los exige antes de llegar al service.

## Clases por capa

### `rental.model`

- `Rental`: se agregan los campos `customerName` y `customerDocument`, ambos de tipo `String`, con sus getters y setters. Se mapean a `customer_name` y `customer_document`, con longitudes de 100 y 20 caracteres respectivamente y sin `nullable = false`, para que Hibernate valide el esquema compatible con los registros existentes.

### `rental.dto`

- `RentalRequest`: se agregan `customerName` y `customerDocument`. Ambos se validan con `@NotBlank`; el nombre admite hasta 100 caracteres y el documento hasta 20 mediante `@Size`. El documento no recibe validaciones de formato o pertenencia a un país. El `@Valid` ya presente en `RentalController` activa estas validaciones y el handler existente expone cada error en la propiedad `errors`.
- `RentalResponse`: se agregan `customerName` y `customerDocument` para devolver los datos del cliente junto con los datos actuales del alquiler.

### `rental.mapper`

- `RentalMapper`: `toEntity` copia el nombre y el documento desde `RentalRequest` hacia `Rental`, y `toResponse` los copia desde la entidad hacia `RentalResponse`. No agrega reglas de negocio ni validaciones.

## Alternativas

- **Decisión:** Guardar los datos del cliente.
  - **Opción elegida:** Los campos `customerName` y `customerDocument` dentro de `Rental`, persistidos en columnas de la tabla `rental`.
  - **Opciones descartadas:** Crear una entidad, una tabla o un endpoint propio para clientes.
  - **Motivo:** La spec pide guardar ambos datos junto con cada alquiler y deja expresamente fuera de alcance el registro independiente de clientes.
- **Decisión:** Exigir el cliente en los alquileres nuevos sin modificar los anteriores.
  - **Opción elegida:** Validaciones obligatorias en `RentalRequest` y columnas que admiten `NULL` en la base, sin backfill.
  - **Opciones descartadas:** Agregar columnas `NOT NULL`, completar los registros anteriores con valores ficticios o exigir los datos solamente en la base.
  - **Motivo:** Bean Validation rechaza los pedidos nuevos incompletos con 400, mientras que las columnas anulables conservan sin cambios los alquileres históricos, tal como define la spec.
