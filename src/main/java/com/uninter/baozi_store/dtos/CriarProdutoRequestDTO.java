package com.uninter.baozi_store.dtos;

import jakarta.validation.constraints.NotBlank;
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
    @NotNull
    private String nome;

    @NotNull
    private BigDecimal preco;

    @NotNull
    private boolean estoque;

    @NotNull
    private int quantidade;

    @NotNull
    private String descricao;
}
