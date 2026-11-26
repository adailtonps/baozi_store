package com.uninter.baozi_store.repository;

import com.uninter.baozi_store.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
