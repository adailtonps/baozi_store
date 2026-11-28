package com.uninter.baozi_store.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class AtualizarPedidoRequestDto {
    @NotNull(message = "ID obrigatório!")
    private Long id;

    @NotNull(message = "Quantidade obrigatória!")
    @Positive(message = "estoque não pode ser negativo!")
    private Integer quantidade;

    private Optional<String> descricao;
}
