/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service.implementacion;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Libro;
import ejerciciopractico2.demo.repository.LibroRepo;
import ejerciciopractico2.demo.service.LibroService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional

public class LibroServiceImpl implements LibroService {

    private final LibroRepo repo;

    @Override
    @Transactional(readOnly = true)
    public List<Libro> listar() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libro> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Libro guardar(Libro l) {
        return repo.save(l);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libro> buscarPorTitulo(String q) {
        return repo.findByTituloContainingIgnoreCase(q);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libro> listarPorCategoria(Long categoriaId) {
        return repo.findByCategoria_Id(categoriaId);
    }
}

