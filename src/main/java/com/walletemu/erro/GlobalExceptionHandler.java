package com.walletemu.erro;

import com.walletemu.hello.HelloNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HelloNotFoundException.class)
    public ProblemDetail naoEncontrado(HelloNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    } // esse primeiro metodo ta como NOT FOUND entao vai devolver 404 se nao encontrar reg

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail dadosInvalidos(MethodArgumentNotValidException ex) {
          ProblemDetail problema = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,  "Dados inválidos");
// esse segundo ta como Bad Request devolvendo 400 se forem invalidos


   Map<String, String> erros = new HashMap<>();
   ex.getBindingResult().getFieldErrors().forEach(erro -> {
       erros.put(erro.getField(), erro.getDefaultMessage());
   });
   problema.setProperty("erros", erros);
   return problema;


    }

}
