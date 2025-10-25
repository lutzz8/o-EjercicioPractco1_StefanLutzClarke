/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.service.implementacion;

/**
 *
 * @author Lutz8
 */
import ejerciciopractico2.demo.domain.Queja;
import ejerciciopractico2.demo.repository.QuejaRepo;
import ejerciciopractico2.demo.service.QuejaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional

public class QuejaServiceImpl  implements QuejaService {

    private final QuejaRepo repo;

    @Override
    @Transactional(readOnly = true)
    public List<Queja> listar() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Queja> buscarPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Queja guardar(Queja q) {
        return repo.save(q);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Queja> listarNoTratadas() {
        return repo.findByTratadoFalse();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Queja> listarPorTipo(Queja.Tipo tipo) {
        return repo.findByTipo(tipo);
    }

    @Override
    public void marcarTratado(Long id) {
        repo.findById(id).ifPresent(q -> {
            q.setTratado(true);
            repo.save(q);
        });
    }
}
