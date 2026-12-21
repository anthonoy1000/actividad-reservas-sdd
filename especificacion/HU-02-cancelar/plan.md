# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): se recibe como parámetro (`LocalDateTime ahora`), nunca usando `LocalDateTime.now()` dentro del servicio.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalArgumentException` en los tres casos, con el mensaje exacto definido en `spec.md`.

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`
