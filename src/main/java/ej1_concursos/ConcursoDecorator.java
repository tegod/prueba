package ej1_concursos;

import java.time.LocalDate;

public class ConcursoDecorator implements GestorConcursos {
    private GestorConcursos gestorConcursos;
    private Notificar notificar;

    public ConcursoDecorator(GestorConcursos gestorConcursos, Notificar notificar) {
        this.gestorConcursos = gestorConcursos;
        this.notificar = notificar;
    }


    @Override
    public void insertarParticipante(Participante participante, LocalDate fechaActual) {
        gestorConcursos.insertarParticipante(participante, fechaActual);

        this.notificar.enviarMail(
                participante.pasarEmail(),
                "Inscripcion a " + nombre(),
                "Participante inscripto correctamente al ¿" + nombre()
        );
    }

    @Override
    public String nombre() {
        return gestorConcursos.nombre();
    }
}
