package cl.rageline.web.crud.dto;

import lombok.Setter;

@Setter // Solo generamos setters automáticos
public class AuthRequest {
    
    private String username;
    private String email; // Agregamos esto por si React lo manda como 'email'
    private String password;

    // Getter inteligente:
    // Si 'username' viene vacío, devuelve el 'email'.
    public String getUsername() {
        if (username != null && !username.isEmpty()) {
            return username;
        }
        return email;
    }

    public String getPassword() {
        return password;
    }
}