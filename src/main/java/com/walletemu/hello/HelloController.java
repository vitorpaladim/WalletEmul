package com.walletemu.hello;

import com.walletemu.hello.dto.HelloRequest;
import com.walletemu.hello.dto.HelloResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
public class HelloController{
    private final HelloService service;

    public HelloController(HelloService service) {
        this.service = service;
    }

    @GetMapping("/hello")
    public HelloResponse hello() {
        return new HelloResponse(UUID.randomUUID(), "Olá, mundo!");
    }

     @PostMapping("/api/v1/hello") // endpoint para criar
             public ResponseEntity<HelloResponse> helloPost( @Valid
                     @RequestBody HelloRequest request) {

                        HelloResponse novo = service.criar(request);
                        return ResponseEntity.status(HttpStatus.CREATED).body(novo);
            }

        @GetMapping("/api/v1/hello/{id}") // endpoint para buscar
        public ResponseEntity<HelloResponse> buscar(@PathVariable UUID id) {

        HelloResponse registro = service.buscar(id);
                if (registro == null) {

                    return ResponseEntity.notFound().build();

                }
            return ResponseEntity.ok(registro);
//                quando chega um get com id, ele chama o service pra procurar reg, se nao achar nada (null), responde 404, se nao respode 200 com o registro
        }



}
