package com.uninter.baozi_store.dtos;

import java.math.BigDecimal;

public record CriarPedidoResponseDto(
        Long id,
        String nome,
        BigDecimal preco,
        int quantidade,
        String descricao
) {
}
