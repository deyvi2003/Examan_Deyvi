package com.jdog.foodexpress.controlador;

import com.jdog.foodexpress.excepcion.RecursoNoEncontradoException;
import com.jdog.foodexpress.modelo.Cliente;
import com.jdog.foodexpress.repositorio.ClienteRepositorio;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {
  private final ClienteRepositorio repo;
  public ClienteControlador(ClienteRepositorio repo){ this.repo = repo; }

  @GetMapping public List<Cliente> listar(){ return repo.findAll(); }

  @GetMapping("/{id}")
  public Cliente obtener(@PathVariable Long id){
    return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));
  }

  @PostMapping
  public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente c){
    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(c));
  }

  @PutMapping("/{id}")
  public Cliente actualizar(@PathVariable Long id, @Valid @RequestBody Cliente c){
    Cliente existente = obtener(id);
    existente.setNombres(c.getNombres());
    existente.setApellidos(c.getApellidos());
    existente.setEmail(c.getEmail());
    existente.setTelefono(c.getTelefono());
    existente.setDireccion(c.getDireccion());
    return repo.save(existente);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Long id){
    repo.delete(obtener(id));
    return ResponseEntity.noContent().build();
  }
}
