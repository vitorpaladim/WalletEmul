package com.walletemu.hello.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HelloRequest(

        @NotBlank
        @Size(max = 50)
        String nome) {
// o pedido tem que ter um nome, se nao = invalido, nao pode ser vazio e term que ter no maximo 50 caracteres

}
