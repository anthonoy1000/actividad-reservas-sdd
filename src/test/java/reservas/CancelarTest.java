package reservas;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class CancelarTest {

    private ServicioReservas servicio;

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
    }

    @Test
    public void cancelarATiempoEliminaReservaYLiberaLaboratorioYCupo() {
        // Verifica: CA-06
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 10, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 2);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 0); // exactamente 2 horas antes

        servicio.cancelar(reserva.getId(), "ana", ahora);

        assertNull(servicio.buscar(reserva.getId()));
        assertTrue(servicio.estaLibre("LAB-1", inicio, inicio.plusHours(2)));
        assertEquals(0, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarConMenosDeDosHorasSeRechaza() {
        // Verifica: CA-07
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 10, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 8, 30); // 1 hora y 30 min antes

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(reserva.getId(), "ana", ahora)
        );
        assertEquals("Solo se puede cancelar con al menos 2 horas de anticipación", ex.getMessage());
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 10, 10, 0);
        Reserva reserva = servicio.reservar("ana", "LAB-1", inicio, 1);
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 7, 0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(reserva.getId(), "luis", ahora)
        );
        assertEquals("No puedes cancelar la reserva de otro estudiante", ex.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        LocalDateTime ahora = LocalDateTime.of(2026, 12, 10, 7, 0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", ahora)
        );
        assertEquals("No existe una reserva con ese id", ex.getMessage());
    }
}
