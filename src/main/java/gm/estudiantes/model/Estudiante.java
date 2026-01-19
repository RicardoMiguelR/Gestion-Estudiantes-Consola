package gm.estudiantes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
// Para no generar codigo repetitivo (boilerplate) se usan anotaciones siguientes de lombok:
@Data // <- Agrega metodos getters y setters automaticamente
@NoArgsConstructor // <- constructores vacios
@AllArgsConstructor // <- constructores con argumentos
@ToString // <- agregar toString
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idEstudiante;

    private String nombre;
    private String apellido;
    private String telefono;
    private String email;
}
