package pe.gob.ministeriopublico.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "distrito_fiscal")
@Data
public class DistritoFiscal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_distrito_fiscal")
    private Long idDistritoFiscal;

    @Column(name = "nombre_distrito")
    private String nombreDistrito;
}