package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipo_personal")
@Data
public class TipoPersonal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_personal")
    private Long idTipoPersonal;

    @Column(name = "nombre_tipo_personal")
    private String nombreTipoPersonal;

    @Column(name = "descripcion")
    private String descripcion;
}