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

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CriarProdutoRequestDTO {
    @NotBlank(message = "nome obrigatório!")
    private String nome;

    @NotNull(message = "preço obrigatório!")
    @Positive(message = "preço deve ser maior que zero!")
    private BigDecimal preco;

    @NotNull(message = "estoque obrigatório!")
    @PositiveOrZero(message = "estoque não pode ser negativo!")
    private Integer estoque;

}
