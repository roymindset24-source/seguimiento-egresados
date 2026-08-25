package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "sede")
@Data
public class Sede {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sede")
    private Long idSede;

    @ManyToOne
    @JoinColumn(name = "id_distrito_fiscal")
    private DistritoFiscal distritoFiscal;

    @Column(name = "nombre_sede")
    private String nombreSede;

    private String direccion;
}