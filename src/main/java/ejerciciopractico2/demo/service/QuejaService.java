/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Queja;

import java.util.List;
import java.util.Optional;
public interface QuejaService {
    List<Queja> listar();
    Optional<Queja> buscarPorId(Long id);
    Queja guardar(Queja q);
    void eliminar(Long id);

    // extras útiles
    List<Queja> listarNoTratadas();
    List<Queja> listarPorTipo(Queja.Tipo tipo);
    void marcarTratado(Long id);
}
