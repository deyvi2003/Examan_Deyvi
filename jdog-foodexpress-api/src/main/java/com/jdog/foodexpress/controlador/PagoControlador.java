package com.jdog.foodexpress.controlador;

import com.jdog.foodexpress.excepcion.RecursoNoEncontradoException;
import com.jdog.foodexpress.modelo.Pago;
import com.jdog.foodexpress.repositorio.PagoRepositorio;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pagos")
public class PagoControlador {
  private final PagoRepositorio repo;
  public PagoControlador(PagoRepositorio repo){ this.repo = repo; }
  @GetMapping public List<Pago> listar(){ return repo.findAll(); }
  @GetMapping("/{id}") public Pago obtener(@PathVariable Long id){
    return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Pago no encontrado"));
  }
  @PostMapping public ResponseEntity<Pago> crear(@RequestBody Pago p){
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
  }
  @PutMapping("/{id}") public Pago actualizar(@PathVariable Long id, @RequestBody Pago p){
    Pago e = obtener(id); e.setPedido(p.getPedido()); e.setMetodo(p.getMetodo()); e.setMonto(p.getMonto()); e.setFechaPago(p.getFechaPago());
    return repo.save(e);
  }
  @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){
    repo.delete(obtener(id)); return ResponseEntity.noContent().build();
  }
}
