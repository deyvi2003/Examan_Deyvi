package com.jdog.foodexpress.controlador;

import com.jdog.foodexpress.excepcion.RecursoNoEncontradoException;
import com.jdog.foodexpress.modelo.Producto;
import com.jdog.foodexpress.repositorio.ProductoRepositorio;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {
  private final ProductoRepositorio repo;
  public ProductoControlador(ProductoRepositorio repo){ this.repo = repo; }
  @GetMapping public List<Producto> listar(){ return repo.findAll(); }
  @GetMapping("/{id}") public Producto obtener(@PathVariable Long id){
    return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));
  }
  @PostMapping public ResponseEntity<Producto> crear(@Valid @RequestBody Producto p){
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(p));
  }
  @PutMapping("/{id}") public Producto actualizar(@PathVariable Long id, @Valid @RequestBody Producto p){
    Producto e = obtener(id);
    e.setNombre(p.getNombre()); e.setPrecio(p.getPrecio()); e.setCategoria(p.getCategoria()); e.setActivo(p.getActivo());
    return repo.save(e);
  }
  @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){
    repo.delete(obtener(id)); return ResponseEntity.noContent().build();
  }
}
