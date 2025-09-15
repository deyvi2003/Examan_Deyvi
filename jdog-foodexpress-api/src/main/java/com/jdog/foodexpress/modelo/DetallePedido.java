package com.jdog.foodexpress.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DetallePedido {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false) private Pedido pedido;
  @ManyToOne(optional = false) private Producto producto;

  @Positive @Column(nullable = false) private Integer cantidad;

  @Positive @Column(nullable = false) private Double precioUnitario;
}
