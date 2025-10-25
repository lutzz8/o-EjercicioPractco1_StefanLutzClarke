/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopractico2.demo.domain;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author Lutz8
 */
@Entity
@Table(name = "libro")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="titulo", nullable=false, length=255)
    private String titulo;

    @Column(nullable=false, length=200)
    private String autor;

    @Column(length=20)
    private String isbn;

    @Lob
    private String descripcion;

    @ManyToOne(optional=false, fetch = FetchType.LAZY)
    @JoinColumn(name="categoria_id")
    private Categoria categoria;

    private LocalDate fechaPublicacion;

    private Boolean disponible = true;

    private BigDecimal precio;

    @Column(name="created_at")
    private LocalDateTime createdAt;
    @Column(name="updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
        if (disponible == null) disponible = true;
    }

    @PreUpdate
    void preUpdate() { updatedAt = LocalDateTime.now(); }
}
