package com.jdog.foodexpress.controlador;

import com.jdog.foodexpress.excepcion.RecursoNoEncontradoException;
import com.jdog.foodexpress.modelo.Categoria;
import com.jdog.foodexpress.repositorio.CategoriaRepositorio;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaControlador {
  private final CategoriaRepositorio repo;
  public CategoriaControlador(CategoriaRepositorio repo){ this.repo = repo; }

  @GetMapping public List<Categoria> listar(){ return repo.findAll(); }
  @GetMapping("/{id}") public Categoria obtener(@PathVariable Long id){
    return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Categoría no encontrada"));
  }
  @PostMapping public ResponseEntity<Categoria> crear(@Valid @RequestBody Categoria c){
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));
  }
  @PutMapping("/{id}") public Categoria actualizar(@PathVariable Long id, @Valid @RequestBody Categoria c){
    Categoria e = obtener(id);
    e.setNombre(c.getNombre());
    e.setDescripcion(c.getDescripcion());
    return repo.save(e);
  }
  @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){
    repo.delete(obtener(id));
    return ResponseEntity.noContent().build();
  }
}
