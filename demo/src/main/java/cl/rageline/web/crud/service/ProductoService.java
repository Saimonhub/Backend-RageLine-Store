package cl.rageline.web.crud.service;


import cl.rageline.web.crud.model.Producto;
import cl.rageline.web.crud.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto obtenerPorId(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Producto guardar(Producto p) {
        return repo.save(p);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}

