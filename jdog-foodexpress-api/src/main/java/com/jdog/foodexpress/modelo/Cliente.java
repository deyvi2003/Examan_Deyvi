package com.jdog.foodexpress.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Cliente {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank private String nombres;
  @NotBlank private String apellidos;

  @Email @NotBlank
  @Column(unique = true, nullable = false)
  private String email;

  @NotBlank private String telefono;
  private String direccion;
}
