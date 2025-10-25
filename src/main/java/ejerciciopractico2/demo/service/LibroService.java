/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Libro;

import java.util.List;
import java.util.Optional;

public interface LibroService {
    List<Libro> listar();
    Optional<Libro> buscarPorId(Long id);
    Libro guardar(Libro l);
    void eliminar(Long id);

    // extras útiles
    List<Libro> buscarPorTitulo(String q);
    List<Libro> listarPorCategoria(Long categoriaId);
}
