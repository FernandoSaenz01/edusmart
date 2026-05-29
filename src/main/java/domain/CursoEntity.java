package domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tbl_cursos_base")
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_curso")
    private Long idCurso;

    @Column(name = "nombre_curso", nullable = false, unique = true, length = 120)
    private String nombreCurso;

    @Column(name = "precio_usd")
    private BigDecimal precioUsd;

    @Column(name = "horas_duracion")
    private Integer horasDuracion;

}