/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.domain;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
/**
 *
 * @author Lutz8
 */

@Entity
@Table(name = "queja")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
public class Queja { 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre_cliente", length=150)
    private String nombreCliente;

    @Column(length=200)
    private String email;

    @Column(length=30)
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(name="tipo", nullable=false, length=12)
    private Tipo tipo = Tipo.CONSULTA;

    @Column(length=200)
    private String asunto;

    @Lob
    @Column(nullable=false)
    private String mensaje;

    @Column(nullable=false)
    private Boolean tratado = false;

    @Column(name="created_at", nullable=false)
    private LocalDateTime createdAt;

    public enum Tipo { QUEJA, SUGERENCIA, CONSULTA }

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        if (tipo == null) tipo = Tipo.CONSULTA;
        if (tratado == null) tratado = false;
    }
}
