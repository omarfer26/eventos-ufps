public package main.java.co.edu.ufps.eventos.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import main.java.co.edu.ufps.eventos.model.Evento;


public interface EventoRepository extends JpaRepository<Evento, Long> {

    
}
