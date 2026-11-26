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
public class CriarPedidoRequestDto {
    @NotNull
    private Long id;

    @NotNull(message = "Nome obrigatório!")
    private String nome;

    @NotNull(message = "Preço obrigatório!")
    private BigDecimal preco;

    @NotNull(message = "Quantidade obrigatória!")
    private int quantidade;

    private String descricao;
}
