package cl.rageline.web.crud.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    @NotBlank
    private String nombre;

    // Ya existe en tu código:
    @NotBlank
    private String descripcion; 

    @Min(0)
    private int stock;

    @Min(1)
    private int precio;
    
    // AÑADIDO: Mapea la 'categoria' del frontend y el 'tipo_producto' del SQL
    private String categoria; 

    // AÑADIDO: Campo necesario para la URL/nombre del archivo de la imagen
    private String imagenUrl; 
}