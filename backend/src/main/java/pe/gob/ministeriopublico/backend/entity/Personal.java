package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "personal")
@Data
public class Personal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_personal")
    private Long idPersonal;

    @ManyToOne
    @JoinColumn(name = "id_tipo_personal")
    private TipoPersonal tipoPersonal;

    private String dni;

    private String nombres;

    @Column(name = "apellido_paterno")
    private String apellidoPaterno;

    @Column(name = "apellido_materno")
    private String apellidoMaterno;

    private String correo;

    private String telefono;
}