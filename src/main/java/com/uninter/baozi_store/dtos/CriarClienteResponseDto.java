package com.uninter.baozi_store.dtos;

import java.time.LocalDate;

public record CriarClienteResponseDto(
        Long id,
        String nome,
        LocalDate clienteDesde
) {
}
