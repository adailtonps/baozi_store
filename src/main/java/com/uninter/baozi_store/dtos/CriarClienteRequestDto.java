package com.uninter.baozi_store.dtos;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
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
    @NotBlank(message = "Nome obrigatório!")
    private String nome;

    @NotNull(message = "Data de cadastro obrigatória")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate clienteDesde;
}
