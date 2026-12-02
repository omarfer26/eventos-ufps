package co.edu.ufps.inscripciones.repository;


import co.edu.ufps.inscripciones.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
}