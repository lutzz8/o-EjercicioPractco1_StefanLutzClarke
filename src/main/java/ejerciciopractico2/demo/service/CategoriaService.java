/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Categoria;

import java.util.List;
import java.util.Optional;
public interface CategoriaService {
    List<Categoria> listar();
    Optional<Categoria> buscarPorId(Long id);
    Optional<Categoria> buscarPorNombre(String nombre);
    Categoria guardar(Categoria c);
    void eliminar(Long id);
}
