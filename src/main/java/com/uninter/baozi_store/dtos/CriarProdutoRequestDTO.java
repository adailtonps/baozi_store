package com.uninter.baozi_store.dtos;

import jakarta.validation.constraints.NotNull;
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
    @NotNull(message = "estoque obrigatório!")
    private String nome;

    @NotNull(message = "estoque obrigatório!")
    private BigDecimal preco;

    @NotNull(message = "estoque obrigatório!")
    private int estoque;

    private String descricao;
}
