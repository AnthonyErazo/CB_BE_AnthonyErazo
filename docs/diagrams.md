## Reglas de negocio (resumen)

- `amount` debe ser **> 0** y con **máximo 2 decimales** → si no, `400`.
- `accountId` debe ser un número **positivo** → si no, `400`.
- **Depósito**: suma al saldo. **Retiro**: resta del saldo.
- Un **retiro no puede dejar el saldo negativo** → `422` (fondos insuficientes).
- El balance y el movimiento se guardan en **una sola transacción**: o ambos, o ninguno.
- Si la cuenta no existe → `404`.

---

## Modelo de datos

![Modelo de datos](./modelo_datos.png)

---

## Diagrama 1 — Consultar cuenta (`GET /api/accounts/{id}`)

![Consultar cuenta](./consultar_cuenta.png)

---

## Diagrama 2 — Registrar un depósito (`POST /api/transactions`, `type = DEPOSIT`)

![Registrar depósito](./registrar_deposito.png)

---

## Diagrama 3 — Registrar un retiro con reglas de negocio (`type = WITHDRAWAL`)

Cubre las cuatro salidas posibles: validación (`400`), cuenta inexistente
(`404`), fondos insuficientes (`422`) y éxito (`201`).

![Registrar retiro](./registrar_retiro.png)
