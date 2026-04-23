package mx.com.edu.utez.Practica.examen.feature.service;


import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.BeanJugador;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.JugadorRepository;
import mx.com.edu.utez.Practica.examen.feature.model.partida.BeanPartida;
import mx.com.edu.utez.Practica.examen.feature.model.partida.EstadoPartida;
import mx.com.edu.utez.Practica.examen.feature.model.partida.PartidaRepository;
import mx.com.edu.utez.Practica.examen.feature.model.tiro.TiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Service
public class PartidaService {
    @Autowired
    private JugadorRepository jugadorRepository;
    @Autowired
    private PartidaRepository partidaRepository;
    @Autowired
    private TiroRepository tiroRepository;
    public BeanPartida iniciarPartida(Long jugadorId, Double apuesta) {
        BeanJugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

        if (!jugador.isActivo()) throw new RuntimeException("Jugador no activo");
        if (jugador.getSaldo() < apuesta) throw new RuntimeException("Saldo insuficiente");

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        BeanPartida partida = new BeanPartida();
        partida.setFecha(new Date());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setJugador(jugador);
        partida.setMontoApuesta(apuesta);

        return partidaRepository.save(partida);
    }




}
