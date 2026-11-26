package com.uninter.baozi_store.repository;

import com.uninter.baozi_store.entity.Cliente;
import com.uninter.baozi_store.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
    boolean existsByIdPedidoAndIdCliente(Pedido pedido, Cliente cliente);
}
