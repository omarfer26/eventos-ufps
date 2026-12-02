package co.edu.ufps.inscripciones.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import java.time.LocalDate;


@Entity
public class Inscripcion {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long eventoId;              // lo envia el cliente
    private String nombreEvento;        // copia del nombre que responde Eventos
    private String codigoEstudiante;    // lo envia el cliente (obligatorio)
    private LocalDate fechaInscripcion; // fecha de hoy
    private LocalDate fechaEvento;      // hoy mas 7 dias
    private String estado;              // CONFIRMADA


    public Inscripcion() {
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public Long getEventoId() { return eventoId; }
    public void setEventoId(Long eventoId) { this.eventoId = eventoId; }


    public String getNombreEvento() { return nombreEvento; }
    public void setNombreEvento(String nombreEvento) { this.nombreEvento = nombreEvento; }


    public String getCodigoEstudiante() { return codigoEstudiante; }
    public void setCodigoEstudiante(String codigoEstudiante) { this.codigoEstudiante = codigoEstudiante; }


    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(LocalDate fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }


    public LocalDate getFechaEvento() { return fechaEvento; }
    public void setFechaEvento(LocalDate fechaEvento) { this.fechaEvento = fechaEvento; }


    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}