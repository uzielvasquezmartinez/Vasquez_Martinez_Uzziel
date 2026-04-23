package mx.com.edu.utez.Practica.examen.feature.model.tiro;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.BeanJugador;
import mx.com.edu.utez.Practica.examen.feature.model.partida.BeanPartida;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "Tiros")
public class BeanTiro {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
        private int suma;
        private int Dado1;
        private int Dado2;
        private boolean EsGanador;
    @ManyToOne
    @JoinColumn(name = "partida_id")
    private BeanPartida partida;
}
