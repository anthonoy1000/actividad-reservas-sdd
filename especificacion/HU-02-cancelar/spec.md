# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que hice previamente **para** liberar el laboratorio y no perder mi cupo si ya no voy a asistir.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa de un estudiante, cuando el estudiante la cancela con al menos 2 horas de anticipación, entonces la reserva se elimina del sistema, el laboratorio vuelve a quedar disponible en ese horario y el estudiante recupera ese cupo en su límite de reservas.
- **CA-07 · Cancelación tardía.** Dado una reserva activa de un estudiante, cuando intenta cancelarla con menos de 2 horas de anticipación, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 2 horas de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva registrada a nombre de otro estudiante, cuando un estudiante distinto intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «No puedes cancelar la reserva de otro estudiante».
- **CA-09 · Reserva inexistente.** Dado un identificador de reserva que no existe en el sistema, cuando un estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «No existe una reserva con ese id».

## Fuera de alcance

- Reprogramar o modificar el horario/laboratorio de una reserva existente (solo se permite cancelar).
