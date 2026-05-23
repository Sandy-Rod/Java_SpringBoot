package sanrod.zona_fit.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data // getters and setters
@NoArgsConstructor //Constructor vacio
@AllArgsConstructor //Constructor con todos los elementos
@ToString //añado el metodo toString
@EqualsAndHashCode

public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //tambien se puede utilizar .AUTO pero no es compatible con todas las bbdd
    private Integer id;
    private String name;
    private String lastName;
    private Integer membership;
}
