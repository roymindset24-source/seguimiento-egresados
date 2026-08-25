package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "estado_equipo")
@Data
public class EstadoEquipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado_equipo")
    private Long idEstadoEquipo;

    @Column(name = "nombre_estado")
    private String nombreEstado;

    private String descripcion;
}