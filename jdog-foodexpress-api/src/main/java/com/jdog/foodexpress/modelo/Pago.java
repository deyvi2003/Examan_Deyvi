package com.jdog.foodexpress.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Pago {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  private Pedido pedido;

  private OffsetDateTime fechaPago = OffsetDateTime.now();

  @Enumerated(EnumType.STRING)
  private Metodo metodo = Metodo.EFECTIVO;

  private Double monto;

  public enum Metodo { EFECTIVO, TARJETA, TRANSFERENCIA }
}
