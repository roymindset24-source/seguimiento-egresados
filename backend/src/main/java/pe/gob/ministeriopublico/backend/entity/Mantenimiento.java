package pe.gob.ministeriopublico.backend.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "mantenimiento")
@Data
public class Mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mantenimiento")
    private Long idMantenimiento;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "id_tipo_mantenimiento")
    private TipoMantenimiento tipoMantenimiento;

    @Column(name = "fecha_mantenimiento")
    private LocalDate fechaMantenimiento;

    private String diagnostico;

    @Column(name = "trabajo_realizado")
    private String trabajoRealizado;

    private String repuesto;

    @Column(name = "responsable_mantenimiento")
    private String responsableMantenimiento;

    private String observacion;

    @Column(name = "fecha_registro")
    private LocalDateTime fechaRegistro;
}