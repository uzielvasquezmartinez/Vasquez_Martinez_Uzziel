package mx.com.edu.utez.Practica.examen.feature.model.partida;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import mx.com.edu.utez.Practica.examen.feature.model.jugador.BeanJugador;

import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table (name = "Partidas")
public class BeanPartida {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;
        private Date fecha;
        private EstadoPartida estado;
private double MontoApuesta;
            @ManyToOne
            @JoinColumn(name = "jugador_id")
            private BeanJugador jugador;


}
