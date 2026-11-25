package com.uninter.baozi_store.repository;

import com.uninter.baozi_store.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto,Long> {
    boolean existsByNome(String name);
}
