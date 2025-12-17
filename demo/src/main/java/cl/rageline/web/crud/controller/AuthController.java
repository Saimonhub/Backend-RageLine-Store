package cl.rageline.web.crud.controller;

import cl.rageline.web.crud.dto.AuthRequest;
import cl.rageline.web.crud.dto.AuthResponse;
import cl.rageline.web.crud.model.Usuario;
import cl.rageline.web.crud.repository.UsuarioRepository;
import cl.rageline.web.crud.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarios;
    private final JwtService jwt;

    public AuthController(UsuarioRepository usuarios, JwtService jwt) {
        this.usuarios = usuarios;
        this.jwt = jwt;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {

        String usuario = request.getUsername();
        String pass = request.getPassword();

        System.out.println("📥 LOGIN RECIBIDO: User='" + usuario + "' Pass='" + pass + "'");

        // 3. Login Normal (Base de Datos)
        if (usuario == null)
            return ResponseEntity.badRequest().body("Falta usuario");

        System.out.println("🔍 Buscando usuario en DB: " + usuario);
        Usuario u = usuarios.findByUsername(usuario)
                .orElseThrow(() -> {
                    System.out.println("❌ Usuario no encontrado en DB");
                    return new RuntimeException("Usuario no encontrado");
                });

        System.out.println("🔑 Contraseña en DB: '" + u.getPassword() + "'");
        System.out.println("🔑 Contraseña recibida: '" + pass + "'");

        if (!u.getPassword().equals(pass)) {
            System.out.println("❌ Contraseñas no coinciden");
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwt.generarToken(u.getUsername(), u.getRol());
        return ResponseEntity.ok(new AuthResponse(token, u.getRol()));
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@RequestBody AuthRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body("Faltan datos");
        }

        if (usuarios.findByUsername(username).isPresent()) {
            return ResponseEntity.badRequest().body("El usuario ya existe");
        }

        Usuario nuevo = new Usuario();
        nuevo.setUsername(username);
        nuevo.setPassword(password); // Guardamos sin hash para coincidir con el login actual
        nuevo.setRol("CLIENTE");

        usuarios.save(nuevo);
        System.out.println(" Usuario registrado: " + username);

        return ResponseEntity.ok("Usuario registrado con éxito");
    }
}