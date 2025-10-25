/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.repository;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Queja;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface QuejaRepo extends JpaRepository<Queja, Long> {
    List<Queja> findByTratadoFalse();
    List<Queja> findByTipo(Queja.Tipo tipo);
}