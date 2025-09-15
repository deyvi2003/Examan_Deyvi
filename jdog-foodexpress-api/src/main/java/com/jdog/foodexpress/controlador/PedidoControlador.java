package com.jdog.foodexpress.controlador;

import com.jdog.foodexpress.excepcion.RecursoNoEncontradoException;
import com.jdog.foodexpress.modelo.Pedido;
import com.jdog.foodexpress.repositorio.PedidoRepositorio;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoControlador {
  private final PedidoRepositorio repo;
  public PedidoControlador(PedidoRepositorio repo){ this.repo = repo; }

  @GetMapping public List<Pedido> listar(){ return repo.findAll(); }
  @GetMapping("/{id}") public Pedido obtener(@PathVariable Long id){
    return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado"));
  }
  @PostMapping public ResponseEntity<Pedido> crear(@RequestBody Pedido p){
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
  }
  @PutMapping("/{id}/estado")
  public Pedido cambiarEstado(@PathVariable Long id, @RequestParam Pedido.EstadoPedido estado){
    Pedido e = obtener(id); e.setEstado(estado); return repo.save(e);
  }
  @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){
    repo.delete(obtener(id)); return ResponseEntity.noContent().build();
  }
}
