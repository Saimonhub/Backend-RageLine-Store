package cl.rageline.web.crud.controller;

import cl.rageline.web.crud.model.Producto;
import cl.rageline.web.crud.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
// 👇 1. Título con emoji y descripción profesional para la sección
@Tag(name = "📦 Gestión de Productos", description = "API para administrar el inventario, precios y stock de RageLine.")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    // 👇 2. Descripción detallada de qué retorna
    @Operation(summary = "📚 Listar catálogo completo", description = "Devuelve la lista de todos los productos disponibles en la tienda. Accesible para Clientes y Admins.")
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "🔍 Buscar producto por ID", description = "Recupera el detalle de un solo producto específico buscando por su identificador único.")
    public ResponseEntity<Producto> obtener(@PathVariable Integer id) {
        Producto p = service.obtenerPorId(id);
        return (p != null) ? ResponseEntity.ok(p) : ResponseEntity.notFound().build();
    }

    @PostMapping
    // 👇 3. Aclaración sobre permisos (Rol Admin)
    @Operation(summary = "➕ Crear nuevo producto", description = "Guarda un producto nuevo en la base de datos. (Requiere Rol ADMIN).")
    public ResponseEntity<Producto> crear(@RequestBody Producto p) {
        return ResponseEntity.ok(service.guardar(p));
    }

    @PutMapping("/{id}")
    @Operation(summary = "✏️ Actualizar producto existente", description = "Modifica los datos (precio, stock, nombre) de un producto existente. (Requiere Rol ADMIN).")
    public ResponseEntity<Producto> actualizar(@PathVariable Integer id, @RequestBody Producto p) {
        p.setIdProducto(id);
        return ResponseEntity.ok(service.guardar(p));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "🗑️ Eliminar producto", description = "Borra permanentemente un producto del inventario. ¡Cuidado! Esta acción no se puede deshacer. (Requiere Rol ADMIN).")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}