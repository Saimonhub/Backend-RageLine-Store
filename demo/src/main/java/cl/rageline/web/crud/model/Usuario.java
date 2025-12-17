package cl.rageline.web.crud.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUsuario;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // demo: sin hash (para la evaluación)

    @Column(nullable = false)
    private String rol; // "ADMIN" o "CLIENTE"

    @Column(nullable = false)
    private boolean activo = true;
}
