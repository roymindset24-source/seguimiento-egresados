package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "despacho")
@Data
public class Despacho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_despacho")
    private Long idDespacho;

    @ManyToOne
    @JoinColumn(name = "id_sede")
    private Sede sede;

    @Column(name = "nombre_despacho")
    private String nombreDespacho;

    @Column(name = "tipo_proceso")
    private String tipoProceso;
}