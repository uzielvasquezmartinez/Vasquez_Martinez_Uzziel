package mx.com.edu.utez.Practica.examen.feature.service;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.JugadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@NoArgsConstructor
@Service
public class JugadorService {
    @Autowired
    private JugadorRepository jugadorRepository;

}
