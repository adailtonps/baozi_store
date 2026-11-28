package com.uninter.baozi_store.exceptions;

import com.uninter.baozi_store.dtos.ErroResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDto> tratarValidacao(
            MethodArgumentNotValidException exception){

        String mensagem = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponseDto(
                        HttpStatus.BAD_REQUEST.value(),
                        mensagem.toString()
                ));
    }

    @ExceptionHandler(ClienteNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDto> clienteNaoEncontrado(
            ClienteNaoEncontradoException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND.value())
                .body(new ErroResponseDto(
                        HttpStatus.NOT_FOUND.value(),
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(NaoExisteProdutoException.class)
    public ResponseEntity<ErroResponseDto> naoExisteProduto(
            NaoExisteProdutoException exception){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErroResponseDto(
                        HttpStatus.NOT_FOUND.value(),
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(NaoExistePedidoException.class)
    public ResponseEntity<ErroResponseDto> naoExistePedido(
            NaoExistePedidoException exception){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErroResponseDto(
                        HttpStatus.NOT_FOUND.value(),
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(JaExisteProdutoException.class)
    public ResponseEntity<ErroResponseDto> jaExisteProduto(
            JaExisteProdutoException exception){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErroResponseDto(
                        HttpStatus.CONFLICT.value(),
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(EstoqueInvalidoException.class)
    public ResponseEntity<ErroResponseDto> estoqueInvalido(
            EstoqueInvalidoException exception){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponseDto(
                        HttpStatus.BAD_REQUEST.value(),
                        exception.getMessage()
                ));
    }

    @ExceptionHandler(QuantidadeInvalidaException.class)
    public ResponseEntity<ErroResponseDto> quantidadeInvalida(
            QuantidadeInvalidaException exception){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErroResponseDto(
                        HttpStatus.BAD_REQUEST.value(),
                        exception.getMessage()
                ));
    }

}
