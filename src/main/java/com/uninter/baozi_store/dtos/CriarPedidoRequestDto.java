package com.uninter.baozi_store.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Optional;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CriarPedidoRequestDto {
    @NotNull(message = "Cliente obrigatório!")
    private Long clienteId;

    @NotNull(message = "Produto obrigatório!")
    private Long produtoId;

    @NotNull(message = "Quantidade obrigatória!")
    @PositiveOrZero(message = "estoque não pode ser negativo!")
    private Integer quantidade;

}
