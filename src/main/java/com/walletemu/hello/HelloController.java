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

        @GetMapping("/api/v1/hello/{id}") // endpoint p buscar
        public ResponseEntity<HelloResponse>
        buscar(@PathVariable UUID id) {
            return ResponseEntity.ok(service.buscar(id));
//                quando chega um get com id, ele chama o service pra procurar reg, se nao achar nada (null), responde 404, se nao respode 200 com o registro
        }

        @GetMapping("/api/v1/hello") // endpoint p listar
        public ResponseEntity<List<HelloResponse>> listar() {
               return ResponseEntity.ok(service.listar());
        }

        @DeleteMapping("/api/v1/hello/{id}") // endpoint p deletar
        public ResponseEntity<Void> deletar(@PathVariable UUID id) {
            service.apagar(id);
            return ResponseEntity.noContent().build();
        }

        @PutMapping("/api/v1/hello/{id}") // endpoint p atualizar
        public ResponseEntity<HelloResponse> atualizar(@PathVariable UUID id, @RequestBody HelloRequest request) {
            HelloResponse atualizado = service.atualizar(id, request);
            return ResponseEntity.ok(atualizado);
        }



}
