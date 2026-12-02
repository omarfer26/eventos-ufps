package co.edu.ufps.inscripciones.dto;


// Lo que Inscripciones necesita saber del servicio de Eventos
// (no se usa la entidad del otro servicio)
public record EventoDto(
        Long id,
        String nombre,
        String lugar,
        Integer cuposDisponibles
) {
}