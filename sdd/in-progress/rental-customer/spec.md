---
id: rental-customer
status: approved
related: rental
---

# Cliente del alquiler

Se necesita saber a quién se le alquila cada equipo. El personal que registra el alquiler carga el nombre y el documento del cliente en el pedido, y el sistema los guarda junto con el alquiler.

## Requisitos

- R2: Registrar el nombre y el documento del cliente en cada alquiler nuevo. Los dos datos son obligatorios, y la respuesta del alquiler los incluye.

## Escenarios

### E8 (R2): Registrar el cliente del alquiler

- **Dado:** Existe un equipo con una tarifa diaria de 100 y sin alquileres.
- **Cuando:** Se solicita su alquiler de 3 días para el cliente Ana Torres, con el documento 30123456.
- **Entonces:** El alquiler queda registrado y se responde 201 con sus datos, el nombre Ana Torres, el documento 30123456 y un importe de 300.

### E9 (R2): Rechazar un alquiler sin el nombre del cliente

- **Dado:** Existe un equipo en el catálogo.
- **Cuando:** Se solicita su alquiler con el documento del cliente y sin su nombre.
- **Entonces:** No se registra el alquiler y se responde 400 con un `ProblemDetail` que tiene un error para el nombre del cliente.

### E10 (R2): Rechazar un alquiler sin el documento del cliente

- **Dado:** Existe un equipo en el catálogo.
- **Cuando:** Se solicita su alquiler con el nombre del cliente y sin su documento.
- **Entonces:** No se registra el alquiler y se responde 400 con un `ProblemDetail` que tiene un error para el documento del cliente.

### E11 (R2): Rechazar un documento demasiado largo

- **Dado:** Existe un equipo en el catálogo.
- **Cuando:** Se solicita su alquiler con un documento del cliente de 21 caracteres.
- **Entonces:** No se registra el alquiler y se responde 400 con un `ProblemDetail` que tiene un error para el documento del cliente.

## Fuera de alcance

- Registrar clientes por separado, con sus propios datos y su propio endpoint.
- Validar que el documento exista o que tenga un formato de algún país.
- Guardar qué empleado registró el alquiler.
- Consultar o listar alquileres, o buscarlos por cliente.

## Preguntas abiertas

- ¿Qué largo máximo tienen el nombre y el documento del cliente?
  Respuesta: El nombre, 100 caracteres. El documento, 20.
- ¿Los escenarios E1 a E7 de la spec `rental` siguen valiendo?
  Respuesta: Sí, y cada pedido de esos escenarios lleva ahora el nombre y el documento del cliente.
- ¿Qué pasa con los alquileres que ya están registrados, sin cliente?
  Respuesta: Quedan como están, sin nombre ni documento. Desde este cambio, todo alquiler nuevo los exige.
