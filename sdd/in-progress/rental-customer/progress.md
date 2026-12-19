---
id: rental-customer
---

# Cliente del alquiler

## Sesiones

### T1
- Hizo: Agregó el nombre y el documento del cliente al alta de alquileres, los persistió con la migración V3 y cubrió E8 en RentalScenarioTests.
- Evidencia: `./scripts/verify.sh` terminó con `BUILD SUCCESS`; 45 tests, 0 fallos y 0 errores.

### T2
- Hizo: Validó el nombre y el documento del cliente en RentalRequest, cubrió E9, E10 y E11 en RentalScenarioTests y actualizó los pedidos de alquiler de SecurityScenarioTests.
- Evidencia: `./scripts/verify.sh` terminó con `BUILD SUCCESS`; 48 tests, 0 fallos y 0 errores.
