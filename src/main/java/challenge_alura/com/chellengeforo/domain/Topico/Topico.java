package challenge_alura.com.chellengeforo.domain.Topico;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")

@Table(name = "topicos")
@Entity(name = "Topico")
public class Topico { //ENTIDAD JPA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(columnDefinition = "TEXTO")
    private String mensaje;
    private String autor;
    private String curso;
    private LocalDateTime fechadecreacion;
    private String estado;


    public Topico(DatosRegistroTopico datos) {
        this.id = null;
        this.titulo = datos.titulo();
        this.mensaje = datos.mensaje();
        this.autor = datos.autor();
        this.curso = datos.curso();
        this.fechadecreacion = LocalDateTime.now(); // Agarra la fecha y hora exacta de hoy
        this.estado = "ACTIVO"; // Le ponemos un estado inicial por defecto
    }

    public void actualizarTopico(@Valid DatosActualizarTopico datosActualizar) {
        if(datosActualizar.titulo() != null) {
            this.titulo = datosActualizar.titulo();
        }
        if(datosActualizar.mensaje() != null) {
            this.mensaje = datosActualizar.mensaje();
        }
        if(datosActualizar.autor() != null) {
            this.autor = datosActualizar.autor();
        }
        if(datosActualizar.curso() != null) {
            this.curso = datosActualizar.curso();
        }
    }
}
