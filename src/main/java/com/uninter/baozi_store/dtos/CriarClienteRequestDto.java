package com.uninter.baozi_store.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CriarClienteRequestDto {
        @NotNull(message = "Nome obrigatório!")
    private String nome;

    @NotNull(message = "Data de cadastro obrigatória")
    private LocalDate clienteDesde;
}
