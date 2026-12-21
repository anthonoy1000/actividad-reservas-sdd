# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que hice previamente **para** liberar el laboratorio y no perder mi cupo si ya no voy a asistir.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa de un estudiante, cuando el estudiante la cancela con la anticipación mínima permitida, entonces la reserva se elimina del sistema.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado una reserva activa de un estudiante, cuando intenta cancelarla con menos de la anticipación mínima permitida, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR: mensaje exacto]».
- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación.
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «No existe una reserva con ese id».

## Fuera de alcance

- Reprogramar o modificar el horario/laboratorio de una reserva existente (solo se permite cancelar).
