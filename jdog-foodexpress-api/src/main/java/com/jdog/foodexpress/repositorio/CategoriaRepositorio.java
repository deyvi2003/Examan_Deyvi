package com.jdog.foodexpress.repositorio;

import com.jdog.foodexpress.modelo.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepositorio extends JpaRepository<Categoria, Long> {}
public interface ClienteRepositorio  extends JpaRepository<Cliente, Long> {}
public interface ProductoRepositorio extends JpaRepository<Producto, Long> {}
public interface PedidoRepositorio   extends JpaRepository<Pedido, Long> {}
public interface PagoRepositorio     extends JpaRepository<Pago, Long> {}
