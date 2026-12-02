package com.walletemu.hello.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HelloRequest(

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 50, message = "O nome não pode ter mais de 50 caracteres")
        String nome) {
// o pedido tem que ter um nome, se nao = invalido, nao pode ser vazio e term que ter no maximo 50 caracteres

}
