package com.walletemu.hello;

import com.walletemu.hello.dto.HelloRequest;
import com.walletemu.hello.dto.HelloResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class HelloService {

//    private final List<HelloResponse> registros = new ArrayList<>();

    private final  HelloRepository repository;

    public HelloService(HelloRepository repository) {
        this.repository = repository;
    }


    public HelloResponse criar(HelloRequest request) {
//        HelloResponse novo = new HelloResponse(UUID.randomUUID(), request.nome());
//        registros.add(novo);
//
//        return novo;

        Hello novo = new Hello(request.nome());
        repository.save(novo);

        return new HelloResponse(novo.getId(), novo.getNome());

    }

    public HelloResponse buscar(UUID id) {
//        for( HelloResponse registro : registros) {
//            if (registro.id().equals(id)){ return registro;
//            }
//        }
//        return null;

        Optional<Hello> resultado = repository.findById(id);

        if (resultado.isEmpty()){
            throw new HelloNotFoundException(id);
        }

        Hello registro = resultado.get();
        return new HelloResponse(registro.getId(), registro.getNome());
    }


    public List<HelloResponse> listar() {
        List<Hello> registros = repository.findAll();
        List<HelloResponse> resposta = new ArrayList<>();


        for (Hello registro : registros) {
            resposta.add(new HelloResponse(registro.getId(), registro.getNome()));
        }

        // resumindo, traz todos reg do banco, pra cada, converta o formato e coloque na lista de resposta, no final retorna esta lista

        return resposta;
    }

    public void apagar(UUID id) {
        if (!repository.existsById(id)) {
            throw new HelloNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public HelloResponse atualizar(UUID id, HelloRequest request) {
        Optional<Hello> resultado = repository.findById(id);
        if (resultado.isEmpty()) {
            throw new HelloNotFoundException(id);
        }
        Hello registro = resultado.get();
        registro.alterarNome(request.nome());
        repository.save(registro);

        return new HelloResponse(registro.getId(), registro.getNome());

    }




}
