package com.jdog.foodexpress.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Producto {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank @Column(nullable = false) private String nombre;

  @Positive @Column(nullable = false) private Double precio;

  @ManyToOne(optional = false)
  private Categoria categoria;

  private Boolean activo = true;
}
