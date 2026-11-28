package com.uninter.baozi_store.dtos;

import java.math.BigDecimal;

public record CriarPedidoResponseDto(
        Long produtoid,
        Long clienteid,
        Long pedidoid,
        int quantidade
) {
}
