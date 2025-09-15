package com.jdog.foodexpress.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pedido {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  private Cliente cliente;

  @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<DetallePedido> detalles = new ArrayList<>();

  private OffsetDateTime fechaCreacion = OffsetDateTime.now();

  @Enumerated(EnumType.STRING)
  private EstadoPedido estado = EstadoPedido.CREADO;

  public enum EstadoPedido { CREADO, PAGADO, EN_PREPARACION, EN_REPARTO, ENTREGADO, CANCELADO }
}
