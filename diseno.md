# Diseño de las pruebas: 05-reservas

**P01**: reservar - Caso normal - Cobrar una estancia corta sin descuento

**Valores Entrada:**
- Parametros entrada: `tarjeta = "1111"`, `entrada = mañana`, `noches = 2`
- Estado inicial: hoy es 2026-03-10

**Valores salida**
- Retorno esperado: `100.0`
- Estado final: cobro de 100.0
- Excepción lanzada: ninguna

---

**P02**: reservar - Valor límite - No aplicar descuento con 6 noches

**Valores Entrada:**
- Parametros entrada: `tarjeta = "1111"`, `entrada = mañana`, `noches = 6`
- Estado inicial: hoy es 2026-03-10

**Valores salida**
- Retorno esperado: `300.0`
- Estado final: cobro de 300.0
- Excepción lanzada: ninguna

---

**P03**: reservar - Valor límite - Aplicar el descuento con 7 noches

**Valores Entrada:**
- Parametros entrada: `tarjeta = "1111"`, `entrada = mañana`, `noches = 7`
- Estado inicial: hoy es 2026-03-10

**Valores salida**
- Retorno esperado: `315.0`
- Estado final: cobro de 315.0
- Excepción lanzada: ninguna

---

**P04**: reservar - Caso de error - Rechazar una fecha de entrada pasada

**Valores Entrada:**
- Parametros entrada: `tarjeta = "1111"`, `entrada = ayer`, `noches = 2`
- Estado inicial: hoy es 2026-03-10

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: no se cobra nada
- Excepción lanzada: `IllegalArgumentException`

---

**P05**: reservar - Caso de error - Avisar de que el pago ha sido rechazado

**Valores Entrada:**
- Parametros entrada: `tarjeta = "1111"`, `entrada = mañana`, `noches = 2`
- Estado inicial: hoy es 2026-03-10 y la pasarela rechaza el cobro

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: un único intento de cobro
- Excepción lanzada: `IllegalStateException`
