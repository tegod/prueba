package ej1_concursos;

import java.time.LocalDate;

public interface GestorConcursos {

    void insertarParticipante(Participante participante, LocalDate fechaActual);

    String nombre();
}
