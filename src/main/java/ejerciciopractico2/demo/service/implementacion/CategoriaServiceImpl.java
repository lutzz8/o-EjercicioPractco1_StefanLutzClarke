/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service.implementacion;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Categoria;
import ejerciciopractico2.demo.repository.CategoriaRepo;
import ejerciciopractico2.demo.service.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional

public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepo repo;

    @Override
    @Transactional(readOnly = true)
    public List<Categoria> listar() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Categoria> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Categoria> buscarPorNombre(String nombre) {
        return repo.findByNombreIgnoreCase(nombre);
    }

    @Override
    public Categoria guardar(Categoria c) {
        return repo.save(c);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
