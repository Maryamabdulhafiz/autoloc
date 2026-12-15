# AutoLoc — Fetch and Cascade Strategies

## JPA Associations

| Association | Mapping | Fetch | Cascade | Justification |
|---|---|---|---|---|
| Contrat → Paiement | OneToMany | LAZY | ALL + orphanRemoval | Payments depend on their contract. |
| Agence → Vehicule | OneToMany | LAZY | None | Vehicles have an independent lifecycle. |
| Agence → Employe | OneToMany | LAZY | None | Employees should not be automatically deleted. |
| Vehicule ↔ Equipement | ManyToMany | LAZY | None | Equipment can be shared between vehicles. |
| Client → Reservation | OneToMany | LAZY | PERSIST | New reservations can be persisted with the client. |
| Reservation → Vehicule | ManyToOne | LAZY | None | Vehicles exist independently of reservations. |
| Reservation ↔ Contrat | OneToOne | LAZY | ALL on Reservation | The contract depends on its reservation. |
| Vehicule → Maintenance | OneToMany | LAZY | PERSIST | Maintenance records can be persisted with the vehicle. |

## Fetch Strategy

LAZY fetching is preferred to avoid loading unnecessary related
entities and improve performance.

EAGER fetching loads related entities immediately.

Both strategies were tested using Contrat and Paiement.
The final configuration uses LAZY fetching.

## Verification

- Cascade persist: Passed
- Cascade delete: Passed
- Orphan removal: Passed
- LAZY fetching: Tested
- EAGER fetching: Passed
- Database schema: 10 tables and 9 expected foreign keys

All eight associations have been implemented.
