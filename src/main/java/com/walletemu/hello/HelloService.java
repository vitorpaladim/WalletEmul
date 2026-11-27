package com.walletemu.hello;

import com.walletemu.hello.dto.HelloRequest;
import com.walletemu.hello.dto.HelloResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class HelloService {

    private final List<HelloResponse> registros = new ArrayList<>();


    public HelloResponse criar(HelloRequest request) {
        HelloResponse novo = new HelloResponse(UUID.randomUUID(), request.nome());
        registros.add(novo);

        return novo;
    }

    public HelloResponse buscar(UUID id) {
        for( HelloResponse registro : registros) {
            if (registro.id().equals(id)){ return registro;
            }
        }
        return null;
    }




}
