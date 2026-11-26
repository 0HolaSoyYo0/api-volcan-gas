package cl.duoc.api_volcan_gas.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor()
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Producto {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @EqualsAndHashCode.Include
    private Long id;

    @Column(name = "nombre", nullable = false, length = 120)
    private String nombre;

    @Column(name = "precio_recarga", precision = 12, scale = 0)
    private BigDecimal precioRecarga;

    @Column(name = "precio_nuevo", precision = 12, scale = 0)
    private BigDecimal precioNuevo;

    @Column(name = "capacidad")
    private Integer capacidad;

    @Column(name = "descripcion", length = 500)
    private String descripcion;

    @Column(name = "imagen", length = 255)
    private String imagen;

    @Column(name = "estado", nullable = false)
    private Integer estado;
}