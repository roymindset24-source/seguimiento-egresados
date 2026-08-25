package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tipo_mantenimiento")
@Data
public class TipoMantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_mantenimiento")
    private Long idTipoMantenimiento;

    @Column(name = "nombre_tipo")
    private String nombreTipo;

    @Column(name = "descripcion")
    private String descripcion;
}