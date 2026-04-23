package mx.com.edu.utez.Practica.examen.feature.model.partida;

import jakarta.persistence.Id;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.BeanJugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PartidaRepository extends JpaRepository<BeanPartida, Long> {





}
