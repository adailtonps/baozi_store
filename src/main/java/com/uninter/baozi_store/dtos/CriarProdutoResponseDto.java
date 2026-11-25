package com.uninter.baozi_store.dtos;

import java.math.BigDecimal;

public record CriarProdutoResponseDto(
        Long idProduto,
        String nome,
        BigDecimal preco,
        boolean estoque,
        int quantidade,
        String descricao
) {
}
