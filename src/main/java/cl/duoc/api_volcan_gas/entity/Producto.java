package cl.duoc.api_volcan_gas.entity;


import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Getter
@Setter
@Table(name = "productos")
public class Producto {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "precio_recarga")
    private BigDecimal precioRecarga;

    @Column(name = "precio_nuevo")
    private BigDecimal precioNuevo;

    private Integer capacidad;
    private String descripcion;
    private String imagen;
    private Integer estado;
    
}
