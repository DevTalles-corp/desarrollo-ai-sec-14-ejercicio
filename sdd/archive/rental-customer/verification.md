---
id: rental-customer
---

# Cliente del alquiler

## Trazabilidad

| Requisito | Escenario | Test | Resultado |
| --- | --- | --- | --- |
| R2 | E8 | `RentalScenarioTests.registeringRentalCustomerReturns201` | Pasa |
| R2 | E9 | `RentalScenarioTests.rentingWithoutCustomerNameReturns400` | Pasa |
| R2 | E10 | `RentalScenarioTests.rentingWithoutCustomerDocumentReturns400` | Pasa |
| R2 | E11 | `RentalScenarioTests.rentingWithTooLongCustomerDocumentReturns400` | Pasa |

## Veredicto

Cumple la spec
