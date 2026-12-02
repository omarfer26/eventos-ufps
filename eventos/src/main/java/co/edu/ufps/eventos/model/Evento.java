package main.java.co.edu.ufps.eventos.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
public class Evento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;


    @NotBlank(message = "El lugar es obligatorio")
    private String lugar;


    @NotNull(message = "Los cupos disponibles son obligatorios")
    @Min(value = 0, message = "Los cupos disponibles no pueden ser negativos")
    private Integer cuposDisponibles;


    public Evento() {
    }


    public Evento(String nombre, String lugar, Integer cuposDisponibles) {
        this.nombre = nombre;
        this.lugar = lugar;
        this.cuposDisponibles = cuposDisponibles;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }


    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }


    public Integer getCuposDisponibles() { return cuposDisponibles; }
    public void setCuposDisponibles(Integer cuposDisponibles) { this.cuposDisponibles = cuposDisponibles; }
}